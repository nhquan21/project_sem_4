package com.cinema.showtimesservice.interfaces;

import com.cinema.showtimesservice.application.ShowtimeService;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeRequest;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ShowtimeController {
    @Autowired
    private ShowtimeService service;

    @GetMapping("/showtimes")
    public ResponseEntity<List<ShowtimeResponse>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @PostMapping("/showtimes")
    public ResponseEntity<ShowtimeResponse> createShowtime(@RequestBody @Valid ShowtimeRequest showtimeRequest) {
        ShowtimeResponse response = service.create(showtimeRequest)
                .orElseThrow(() -> new RuntimeException("Cannot create showtime"));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/showtimes/{publicId}")
    public ResponseEntity<ShowtimeResponse> findById(@PathVariable UUID publicId){
        return ResponseEntity.ok(service.findById(publicId));
    }

    @DeleteMapping("/showtimes/{publicId}")
    public ResponseEntity<Void> deleteById(@PathVariable("publicId") UUID publicId){
        service.delete(publicId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/showtimes/Find-movieId/{movieId}")
    public ResponseEntity<List<ShowtimeResponse>> findByMovieId(@PathVariable("movieId") String movieId){
        return ResponseEntity.ok(service.findByMovieId(movieId));
    }

}
