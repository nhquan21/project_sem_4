package com.cinema.movieservice.interfaces;

import com.cinema.movieservice.application.MovieService;
import com.cinema.movieservice.infrastructure.persistence.MovieEntity;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieRequest;
import com.cinema.movieservice.infrastructure.persistence.dto.MovieResponse;
import com.cinema.movieservice.infrastructure.persistence.dto.Rating;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @PostMapping(consumes = {"multipart/form-data"})
    public ResponseEntity<String> create(
            @RequestParam("title") String title,
            @RequestParam("genre") String genre,
            @RequestParam("description") String description,
            @RequestParam("duration_minutes") int durationMinutes,
            @RequestParam("rating") String rating,
            @RequestParam("price") Double price,
            @RequestParam("release_date") @DateTimeFormat(pattern = "dd/MM/yyyy") Date releaseDate,
            @RequestParam("file") MultipartFile file) {

        MovieRequest movieRequest = new MovieRequest();
        movieRequest.setTitle(title);
        movieRequest.setGenre(genre);
        movieRequest.setDescription(description);
        movieRequest.setDuration_minutes(durationMinutes);
        movieRequest.setRating(rating);
        movieRequest.setPrice(price);
        movieRequest.setRelease_date(releaseDate);

        return ResponseEntity.ok(movieService.create(movieRequest, file));
    }


    @GetMapping
    public ResponseEntity<List<MovieEntity>> getAllMovies() {
        return ResponseEntity.ok(movieService.findAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> findMovieById(@PathVariable("id") String id) {
        return ResponseEntity.ok(movieService.findById(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") String id) {
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
