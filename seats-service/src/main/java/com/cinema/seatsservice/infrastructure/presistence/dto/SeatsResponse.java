package com.cinema.seatsservice.infrastructure.presistence.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record SeatsResponse(
        UUID publicId,
        String seatNumber,
        String rowNumber,
        Long hallId,
        SeatType seatType,
        boolean active,
        String position,
        BigDecimal price
                            ){
}
