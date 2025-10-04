package com.cinema.bookingservice.booking.bookingSeatsClient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SeatPriceResponse {
    private List<BookingSeatsResponse> seats;
    private BigDecimal totalPrice;
}
