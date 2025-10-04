package com.cinema.bookingservice.booking.interfaces;

import com.cinema.bookingservice.booking.application.BookingService;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.BookingRequest;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.StatusType;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody @Valid BookingRequest bookingRequest) {


        var booking = bookingService.createPending(bookingRequest);

        return ResponseEntity.ok(Map.of(
                "bookingId", booking.id(),
                "status", booking.status()
        ));
    }

    @PostMapping("/{id}/confirm")
    public ResponseEntity<?> confirm(@PathVariable("id") Long id) {
        bookingService.confirmBooking(id);
        return ResponseEntity.ok(Map.of("status", "CONFIRMED"));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable("id") Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.ok(Map.of("status", "CANCELLED"));
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable("id") Long id) {
        return bookingService.getBooking(id)
                .map(b -> ResponseEntity.ok(Map.of(
                        "id", b.getId(),
                        "status", b.getStatus(),
                        "qrCode", b.getConfirmationCode()
                )))
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping("/validate/{code}")
    public ResponseEntity<?> validate(@PathVariable("code") String code) {
        return bookingService.findByConfirmationCode(code)
                .filter(b -> b.getStatus() == StatusType.CONFIRMED)
                .map(b -> ResponseEntity.ok(Map.of(
                        "bookingId", b.getId(),
                        "status", "VALID",
                        "userId", b.getUserId(),
                        "showtimeId", b.getShowtimeId()
                )))
                .orElse(ResponseEntity.badRequest().body(Map.of("status", "INVALID")));
    }

}
