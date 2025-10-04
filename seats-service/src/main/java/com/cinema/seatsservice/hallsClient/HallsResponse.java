package com.cinema.seatsservice.hallsClient;

import lombok.Data;

import java.util.UUID;

@Data
public class HallsResponse {
    private Long id;
    private String name;
    private int capacity;
    private UUID publicId;
}
