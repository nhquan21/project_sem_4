package com.cinema.bookingseatsservice.application;

import com.cinema.bookingseatsservice.bookingClient.BookingClient;
import com.cinema.bookingseatsservice.persistence.BookingSeatEntity;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsRequest;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsResponse;
import com.cinema.bookingseatsservice.persistence.dto.StatusType;
import com.cinema.bookingseatsservice.persistence.mapper.BookingSeatMapper;
import com.cinema.bookingseatsservice.persistence.repository.JpaBookingSeatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingSeatService {
    private final JpaBookingSeatsRepository bookingSeatsRepository;
    private final BookingSeatMapper bookingSeatMapper;
    private final BookingClient bookingClient;

    public List<BookingSeatsResponse> getAllBookingSeats() {
        return bookingSeatsRepository.findAll()
                .stream()
                .map(bookingSeatMapper::toBookingResponse)
                .collect(Collectors.toList());
    }

    public List<BookingSeatsResponse> findByShowtimeId(Long showtimeId) {
        return bookingSeatsRepository.findByShowtimeId(showtimeId)
                .stream()
                .map(bookingSeatMapper::toBookingResponse)
                .collect(Collectors.toList());
    }

    public List<BookingSeatsResponse> findByBookingId(Long bookingId) {
        return bookingSeatsRepository.findByBookingId(bookingId)
                .stream()
                .map(bookingSeatMapper::toBookingResponse)
                .collect(Collectors.toList());
    }

    public boolean isSeatBooked(Long showtimeId, Long seatId, List<StatusType> statuses) {
        return bookingSeatsRepository.existsByShowtimeIdAndSeatIdsAndBookingStatusIn(
                showtimeId,
                seatId,
                statuses
        );
    }

    public void createSeats(BookingSeatsRequest request) {
        if (request.getSeatIds() == null || request.getSeatIds().isEmpty()) {
            throw new IllegalArgumentException("seatIds cannot be null or empty");
        }
        if (bookingClient.getByBookingId(request.getBookingId()) == null) {
            throw new IllegalArgumentException("Booking not found: " + request.getBookingId());
        }

        List<BookingSeatEntity> bsList = request.getSeatIds().stream()
                .map(sid -> BookingSeatEntity.builder()
                        .bookingId(request.getBookingId())
                        .seatIds(sid)
                        .showtimeId(request.getShowtimeId())
                        .bookingStatus(StatusType.PENDING)
                        .price(BigDecimal.ZERO)
                        .createdDate(Instant.now())
                        .build())
                .collect(Collectors.toList());

        bookingSeatsRepository.saveAll(bsList);
    }
    @Transactional
    public void updateSeatStatus(Long bookingId, StatusType status) {
        List<BookingSeatEntity> seats = bookingSeatsRepository.findByBookingId(bookingId);
        seats.forEach(s -> s.setBookingStatus(status));
        bookingSeatsRepository.saveAll(seats);
    }
}
