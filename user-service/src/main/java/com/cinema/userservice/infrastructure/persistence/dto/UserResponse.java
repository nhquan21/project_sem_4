package com.cinema.userservice.infrastructure.persistence.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record UserResponse (

        String firstName,

        String lastName,
        String email,

        String keycloakId,
        String password
){
}
