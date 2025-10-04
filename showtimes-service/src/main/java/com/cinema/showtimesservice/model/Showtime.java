package com.cinema.showtimesservice.model;

import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Data
public class Showtime {
    private Date startTime;
    private Date endTime;
    private String movieId;
    private UUID publicId;
    private Long hallId;
}
