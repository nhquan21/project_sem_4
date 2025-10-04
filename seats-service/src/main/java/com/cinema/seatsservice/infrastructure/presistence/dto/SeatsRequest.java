package com.cinema.seatsservice.infrastructure.presistence.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class SeatsRequest {
    private UUID publicId;
}
