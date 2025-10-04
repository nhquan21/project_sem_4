package com.cinema.hallsservice.infrastructure.persistence.dto;

import java.util.UUID;

public record HallsResponse (Long id,String name, int capacity, UUID publicId){
}
