package com.cinema.userservice.exception;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserEntityNotFoundException extends RuntimeException {
    private final String msg;
}
