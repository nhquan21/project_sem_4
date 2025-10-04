package com.cinema.hallsservice.model;

import jakarta.persistence.Column;
import lombok.Data;

import java.util.UUID;


@Data
public class Halls {
    private Long id;
    private String name;
    private int capacity;
    private UUID publicId;
}
