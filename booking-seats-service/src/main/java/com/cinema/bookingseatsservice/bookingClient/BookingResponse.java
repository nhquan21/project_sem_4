package com.cinema.bookingseatsservice.bookingClient;

import com.cinema.bookingseatsservice.persistence.dto.StatusType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Builder
public record BookingResponse(
        Long id,
        StatusType status,
        BigDecimal totalPrice,
        String confirmationCode,
        Long userId,
        Long showtimeId
) {}
