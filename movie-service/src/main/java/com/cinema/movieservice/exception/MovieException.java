package com.cinema.movieservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class MovieException extends RuntimeException {
    public MovieException(String message) {
        super(message);
    }
}
