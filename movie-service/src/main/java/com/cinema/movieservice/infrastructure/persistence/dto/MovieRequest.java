package com.cinema.movieservice.infrastructure.persistence.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MovieRequest {
    private String id;
    @NotBlank(message = "Movie title is required")
    @Size(min = 2, max = 100, message = "Movie title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Movie genre is required")
    private String genre;

    private String image; // có thể để trống, thường là link ảnh upload

    @NotBlank(message = "Movie description is required")
    @Size(min = 10, max = 500, message = "Movie description must be between 10 and 500 characters")
    private String description;

    @Positive(message = "Duration must be greater than 0")
    private int duration_minutes;

    @Pattern(
            regexp = "G|PG|PG-13|R|NC-17",
            message = "Rating must be one of: G, PG, PG-13, R, NC-17"
    )
    private String rating;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private Double price;
    private Date release_date;


}
