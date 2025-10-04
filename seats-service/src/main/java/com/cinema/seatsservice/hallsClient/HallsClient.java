package com.cinema.seatsservice.hallsClient;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;
import java.util.UUID;

@FeignClient(
        name = "halls-service"
)
public interface HallsClient {
    @GetMapping("api/v1/halls/{publicId}")
    HallsResponse findByHallId(@PathVariable("publicId") UUID publicId);
}
