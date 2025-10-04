package com.cinema.hallsservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class HallsEntityNotFoundException extends RuntimeException {
    public HallsEntityNotFoundException(String message) {
        super(message);
    }
}
