package com.cinema.bookingservice.booking.application;

import com.cinema.bookingservice.booking.bookingSeatsClient.BookingSeatsClient;
import com.cinema.bookingservice.booking.bookingSeatsClient.BookingSeatsRequest;
import com.cinema.bookingservice.booking.infrastructure.persistence.BookingEntity;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.BookingRequest;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.BookingResponse;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.StatusType;
import com.cinema.bookingservice.booking.infrastructure.persistence.repository.JpaBookingRepository;
import com.cinema.bookingservice.booking.seatsClient.SeatsClient;
import com.cinema.bookingservice.redis.RedisLockService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final JpaBookingRepository bookingRepo;
    private final RedisLockService redisLockService;
    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final BookingSeatsClient bookingSeatsClient;
    private final SeatsClient seatsClient;
    private final RedisTemplate<String, String> redisTemplate;
    private final long pendingTtlMinutes = 1;

    public BookingResponse createPending(BookingRequest bookingRequest) {
        Long userId = bookingRequest.getUserId();
        Long showtimeId = bookingRequest.getShowtimeId();
        List<Long> seatIds = bookingRequest.getSeatIds();

        // 1. Lock ghế
        boolean locked = redisLockService.tryLockSeats(showtimeId, seatIds, Duration.ofMinutes(pendingTtlMinutes));
        if (!locked) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Seats locked by others");
        }

        // 2. Tính giá từ seats-service
        var seatInfo = seatsClient.calculatePrice(seatIds);

        // 3. Lưu booking trong transaction riêng
        BookingEntity saved = savePendingBooking(userId, showtimeId, seatInfo.getTotalPrice());

        // 4. Gọi booking-seats-service
        BookingSeatsRequest request = new BookingSeatsRequest(saved.getId(), showtimeId, seatIds);
        try {
            bookingSeatsClient.createSeats(request);
        } catch (feign.FeignException e) {
            // rollback thủ công
            bookingRepo.deleteById(saved.getId());
            redisLockService.unlockSeats(showtimeId, seatIds);
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Failed to reserve seats: " + e.getMessage());
        }

        // 5. Tạo key Redis với TTL
        String key = "booking:pending:" + saved.getId();
        redisTemplate.opsForValue().set(key, "LOCKED", Duration.ofMinutes(pendingTtlMinutes));

        // 6. Gửi Kafka event (nên có try-catch nữa để tránh ghế bị lock vĩnh viễn nếu Kafka fail)
        try {
            kafkaTemplate.send("booking-events",
                    Map.of(
                            "type", "BOOKING_CREATED",
                            "bookingId", saved.getId(),
                            "userId", userId,
                            "showtimeId", showtimeId,
                            "seatIds", seatIds
                    )
            );
        } catch (Exception ex) {
            redisLockService.unlockSeats(showtimeId, seatIds);
            bookingRepo.deleteById(saved.getId());
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Kafka publish failed");
        }

        // 7. Trả về DTO
        return BookingResponse.builder()
                .id(saved.getId())
                .status(saved.getStatus())
                .totalPrice(saved.getTotalPrice())
                .confirmationCode(saved.getConfirmationCode())
                .userId(saved.getUserId())
                .showtimeId(saved.getShowtimeId())
                .build();
    }

    @Transactional
    protected BookingEntity savePendingBooking(Long userId, Long showtimeId, BigDecimal totalPrice) {
        BookingEntity b = BookingEntity.builder()
                .userId(userId)
                .showtimeId(showtimeId)
                .status(StatusType.PENDING)
                .totalPrice(totalPrice)
                .createdDate(Instant.now())
                .build();
        return bookingRepo.saveAndFlush(b);
    }



    @Transactional
    public void confirmBooking(Long bookingId) {
        BookingEntity b = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));

        if (b.getStatus() != StatusType.PENDING)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Booking not pending");

        b.setStatus(StatusType.CONFIRMED);
        b.setConfirmationCode(generateConfirmationCode());
        bookingRepo.save(b);

        // 👉 update seats
        bookingSeatsClient.confirmSeats(bookingId);

        // Gửi event xác nhận
        kafkaTemplate.send("booking-events",
                Map.of(
                        "type", "BOOKING_CONFIRMED",
                        "bookingId", bookingId,
                        "confirmationCode", b.getConfirmationCode(),
                        "userId", b.getUserId()
                )
        );
    }

    @Transactional
    public void cancelBooking(Long bookingId) {
        BookingEntity b = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));

        b.setStatus(StatusType.CANCELLED);
        bookingRepo.save(b);

        // 👉 update seats
        bookingSeatsClient.cancelSeats(bookingId);

        kafkaTemplate.send("booking-events",
                Map.of(
                        "type", "BOOKING_CANCELLED",
                        "bookingId", bookingId,
                        "userId", b.getUserId()
                )
        );
        redisTemplate.delete("booking:pending:" + bookingId);
    }


    public Optional<BookingEntity> getBooking(Long bookingId) {
        return bookingRepo.findById(bookingId);
    }
    public Optional<BookingEntity> findByConfirmationCode(String code) {
        return bookingRepo.findByConfirmationCode(code);
    }
    private String generateConfirmationCode() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
    }



}
