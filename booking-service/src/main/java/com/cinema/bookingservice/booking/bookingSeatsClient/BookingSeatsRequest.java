package com.cinema.bookingservice.booking.bookingSeatsClient;

import java.util.List;

public record BookingSeatsRequest(
        Long bookingId,
        Long showtimeId,
        List<Long> seatIds
) {}