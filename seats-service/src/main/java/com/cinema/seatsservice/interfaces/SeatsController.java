package com.cinema.seatsservice.interfaces;

import com.cinema.seatsservice.application.SeatsService;
import com.cinema.seatsservice.exception.SeatsNotFoundException;
import com.cinema.seatsservice.infrastructure.presistence.dto.SeatPriceResponse;
import com.cinema.seatsservice.infrastructure.presistence.dto.SeatsRequest;
import com.cinema.seatsservice.infrastructure.presistence.dto.SeatsResponse;
import com.cinema.seatsservice.infrastructure.presistence.mapper.SeatsMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/seats")
public class SeatsController {
    @Autowired
    private SeatsService seatsService;

    @GetMapping
    public ResponseEntity<List<SeatsResponse>> getAllSeats() {
        return ResponseEntity.status(HttpStatus.OK).body(seatsService.findAllSeats());
    }
    @PostMapping
    public ResponseEntity<List<UUID>> createSeat(@RequestBody @Valid SeatsRequest seatsRequest) {
        var publicId = seatsService.create(seatsRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(publicId);
    }
    @GetMapping("/{hallId}")
    public ResponseEntity<List<SeatsResponse>> getAllSeatsByHallId(@PathVariable("hallId") Long hallId) {
        return ResponseEntity.ok(seatsService.findByHallIdAndActiveTrue(hallId));
    }
    @GetMapping("/seats-number/{seatNumber}")
    public ResponseEntity<SeatsResponse> findBySeatNumber(@PathVariable("seatNumber") String seatNumber) throws SeatsNotFoundException {
        return ResponseEntity.ok(seatsService.findBySeatNumber(seatNumber));
    }
    @PostMapping("/calculate-price")
    public ResponseEntity<SeatPriceResponse> calculatePrice(@RequestBody List<Long> seatIds) throws SeatsNotFoundException {
        return ResponseEntity.ok(seatsService.calculatePrice(seatIds));
    }

}
