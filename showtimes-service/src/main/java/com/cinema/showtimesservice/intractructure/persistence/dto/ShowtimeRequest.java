package com.cinema.showtimesservice.intractructure.persistence.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class ShowtimeRequest {
    @NotNull(message = "Showtime StartDate is required")
    @Future(message = "Start time must be in the future")
    private Date startTime;
    @NotNull(message = "Showtime EndDate is required")
    @Future(message = "End time must be in the future")
    private Date endTime;
    @NotNull(message = "Showtime movieId is required")
    private String movieId;
    @NotNull(message = "Showtime hallId is required")
    private Long hallId;

}
