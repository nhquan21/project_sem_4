package com.cinema.seatsservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SeatsNotFoundException extends Exception {
    public SeatsNotFoundException(String message) {
        super(message);
    }
}
