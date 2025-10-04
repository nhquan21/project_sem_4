package com.cinema.bookingseatsservice.interfaces;

import com.cinema.bookingseatsservice.application.BookingSeatService;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsRequest;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsResponse;
import com.cinema.bookingseatsservice.persistence.dto.StatusType;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/booking-seats")
@RequiredArgsConstructor
public class BookingSeatController {
    private final BookingSeatService bookingSeatService;

    @GetMapping("/{showtimeId}/{seatId}/status")
    public ResponseEntity<Boolean> checkSeatStatus(@PathVariable Long showtimeId,
                                                   @PathVariable Long seatId) {
        List<StatusType> statuses = List.of(StatusType.PENDING, StatusType.CONFIRMED);
        boolean isBooked = bookingSeatService.isSeatBooked(showtimeId, seatId, statuses);
        return ResponseEntity.ok(isBooked);
    }

    @GetMapping
    public ResponseEntity<List<BookingSeatsResponse>> findAll() {
        return ResponseEntity.ok(bookingSeatService.getAllBookingSeats());
    }

    @GetMapping("/findByShowtimeId/{id}")
    public ResponseEntity<List<BookingSeatsResponse>> findByShowtimeId(@PathVariable Long id) {
        return ResponseEntity.ok(bookingSeatService.findByShowtimeId(id));
    }

    @GetMapping("/findByBookingId/{id}")
    public ResponseEntity<List<BookingSeatsResponse>> findByBookingId(@PathVariable Long id) {
        return ResponseEntity.ok(bookingSeatService.findByBookingId(id));
    }

    @PostMapping("/create")
    public ResponseEntity<?> createSeats(@RequestBody BookingSeatsRequest request) {
        try {
            bookingSeatService.createSeats(request);
            return ResponseEntity.ok("SEATS_CREATED");
        } catch (Exception e) {
            e.printStackTrace(); // log ra console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Failed to create seats",
                            "message", e.getMessage()
                    ));
        }
    }
    @PutMapping("/{bookingId}/confirm")
    public ResponseEntity<String> confirmSeats(@PathVariable Long bookingId) {
        bookingSeatService.updateSeatStatus(bookingId, StatusType.CONFIRMED);
        return ResponseEntity.ok("SEATS_CONFIRMED");
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<String> cancelSeats(@PathVariable Long bookingId) {
        bookingSeatService.updateSeatStatus(bookingId, StatusType.CANCELLED);
        return ResponseEntity.ok("SEATS_CANCELLED");
    }
}
