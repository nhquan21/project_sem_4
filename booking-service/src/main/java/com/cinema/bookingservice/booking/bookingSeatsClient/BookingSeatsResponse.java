package com.cinema.bookingservice.booking.bookingSeatsClient;

import com.cinema.bookingservice.booking.infrastructure.persistence.dto.StatusType;

import java.math.BigDecimal;

public record BookingSeatsResponse(
        Long bookingId,
        Long showtimeId,
        Long seatIds,
        BigDecimal price,
        StatusType bookingStatus
) {}