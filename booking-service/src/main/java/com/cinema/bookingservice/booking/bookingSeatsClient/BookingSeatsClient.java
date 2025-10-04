package com.cinema.bookingservice.booking.bookingSeatsClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "booking-seats-service")
public interface BookingSeatsClient {

    @PostMapping("/api/v1/booking-seats/create")
    void createSeats(@RequestBody BookingSeatsRequest request);

    @PutMapping("/api/v1/booking-seats/{bookingId}/confirm")
    void confirmSeats(@PathVariable("bookingId") Long bookingId);

    @PutMapping("/api/v1/booking-seats/{bookingId}/cancel")
    void cancelSeats(@PathVariable("bookingId") Long bookingId);

}
