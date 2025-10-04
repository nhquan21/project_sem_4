package com.cinema.movieservice.infrastructure.persistence.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.Getter;

import java.util.Date;

public record MovieResponse (String id,String title,String genre,Double price,String image,String description,int duration_minutes,String rating,Date release_date){
}
