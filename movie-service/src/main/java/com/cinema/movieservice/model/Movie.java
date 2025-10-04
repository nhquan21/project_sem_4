package com.cinema.movieservice.model;

import com.cinema.movieservice.infrastructure.persistence.dto.Rating;
import lombok.Data;

import java.util.Date;

@Data
public class Movie {
    private String id;
    private String title;
    private String genre;
    private String image;
    private String description;
    private int duration_minutes;
    private Rating rating;
    private Double price;
    private Date release_date;
}
