package com.cinema.apigateway.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UserRequest (
        @NotNull(message = "User firstname is required")
        String firstName,
        @NotNull(message = "User lastname is required")
        String lastName,
        @Email(message = "User email not is a valid email address")
        @NotNull(message = "User email is required")
        String email,

        @NotBlank(message = "User password is required")
        String password
){

}
