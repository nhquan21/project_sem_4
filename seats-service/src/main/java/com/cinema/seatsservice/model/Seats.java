package com.cinema.seatsservice.model;

import com.cinema.seatsservice.infrastructure.presistence.dto.SeatType;
import jakarta.persistence.Column;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Data
public class Seats {
    private String seatNumber;
    private String rowNumber;
    private SeatType seatType;
    private boolean active;
    private String position;
    private Long hallId;
    private UUID publicId;
    private BigDecimal price;
}
