package com.cinema.showtimesservice.intractructure.persistence.dto;

import java.util.Date;
import java.util.UUID;

public record ShowtimeResponse (
        UUID publicId,
        Date startTime,
        Date endTime,
        String movieId,
        Long hallId
){
}
