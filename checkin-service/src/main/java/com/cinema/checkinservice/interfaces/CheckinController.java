package com.cinema.checkinservice.interfaces;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api/v1/checkin")
@RequiredArgsConstructor
public class CheckinController {
    private final RestTemplate restTemplate;

    @PostMapping("/{code}")
    public ResponseEntity<?> checkin(@PathVariable String code) {
        String url = "http://localhost:8222/api/v1/bookings/validate/" + code;
        try {
            var resp = restTemplate.getForEntity(url, String.class);
            if (resp.getStatusCode().is2xxSuccessful()) return ResponseEntity.ok("CHECKED_IN");
            return ResponseEntity.badRequest().body("INVALID");
        } catch (Exception e) {
            return ResponseEntity.status(400).body("INVALID");
        }
    }
}
