package com.cinema.userservice.handler;

import com.cinema.userservice.exception.UserEntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.Field;
import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserEntityNotFoundException.class)
    public ResponseEntity<String> handle(UserEntityNotFoundException e) {
        return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handle(MethodArgumentNotValidException e) {
        var error = new HashMap<String,String>();
        e.getBindingResult().getAllErrors().forEach((errorField) -> {
            var fieldName = ((FieldError)errorField).getField();
            var errorMessage = errorField.getDefaultMessage();
            error.put(fieldName, errorMessage);
        });
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(error));
    }
}
