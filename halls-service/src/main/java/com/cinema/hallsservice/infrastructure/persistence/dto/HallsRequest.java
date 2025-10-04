package com.cinema.hallsservice.infrastructure.persistence.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.util.UUID;

@Data
@ToString
public class HallsRequest {
    @NotBlank(message = "Halls name is required")
    private String name;
    @NotNull(message = "Halls capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private int capacity;
    private UUID publicId;
}
