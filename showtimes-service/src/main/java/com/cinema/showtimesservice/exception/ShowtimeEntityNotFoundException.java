package com.cinema.showtimesservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class ShowtimeEntityNotFoundException extends RuntimeException {
    public ShowtimeEntityNotFoundException(String message) {
        super(message);
    }
}
