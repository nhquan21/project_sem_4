package com.cinema.bookingservice.booking.infrastructure.persistence.dto;


import lombok.Builder;

import java.math.BigDecimal;
import java.util.List;

@Builder
public record BookingResponse(
        Long id,
        StatusType status,
        BigDecimal totalPrice,
        String confirmationCode,
        Long userId,
        Long showtimeId
) {}
