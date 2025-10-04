package com.cinema.hallsservice.interfaces;

import com.cinema.hallsservice.application.HallsService;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsRequest;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController()
@RequestMapping("/api/v1/halls")
public class HallsController {
    @Autowired
    private HallsService hallsService;

    @GetMapping
    public ResponseEntity<List<HallsResponse>> findAll() {
        return ResponseEntity.ok(hallsService.findAllHalls());
    }

    @PostMapping
    public ResponseEntity<UUID> createHall(@RequestBody @Valid HallsRequest hallsRequest) {
        return ResponseEntity.ok(hallsService.create(hallsRequest));
    }

    @DeleteMapping("/{publicId}")
    public ResponseEntity<Void> deleteHall(@PathVariable("publicId") UUID publicId) {
        hallsService.delete(publicId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{publicId}")
    public ResponseEntity<Void> updateHall(@RequestBody @Valid HallsRequest hallsRequest,@PathVariable("publicId") UUID publicId) {
        hallsService.update(publicId, hallsRequest);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{publicId}")
    public ResponseEntity<HallsResponse> findHallByPublicId(@PathVariable("publicId") UUID publicId) {
        return ResponseEntity.ok(hallsService.findHallByPublicId(publicId));
    }
}
