package com.cinema.movieservice.infrastructure.persistence;

import com.cinema.movieservice.infrastructure.persistence.dto.Rating;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document(collection = "movies_db")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
public class MovieEntity {
//    @Transient
//    public static final String SEQUENCE_NAME = "movies_sequence";
    @Id
    private String id;
    private String title;
    private String genre;
    private String image;
    private Double price;
    private String description;
    private int duration_minutes;
    private Rating rating;
    private Date release_date;
}
