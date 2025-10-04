package com.cinema.bookingseatsservice.bookingClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "booking-service")
public interface BookingClient {
    @GetMapping("/api/v1/bookings/{id}")
    BookingResponse getByBookingId(@PathVariable("id") Long bookingId);
}
