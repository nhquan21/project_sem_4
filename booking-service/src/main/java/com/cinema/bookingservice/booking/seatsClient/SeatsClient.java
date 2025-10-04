package com.cinema.bookingservice.booking.seatsClient;

import com.cinema.bookingservice.booking.bookingSeatsClient.SeatPriceResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "seats-service")
public interface SeatsClient {
    @PostMapping("/api/v1/seats/calculate-price")
    SeatPriceResponse calculatePrice(@RequestBody List<Long> seatIds);
}
