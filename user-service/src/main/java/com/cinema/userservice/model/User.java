package com.cinema.userservice.model;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class User {
        @NotNull(message = "User firstname is required")
        private String firstName;
        @NotNull(message = "User lastname is required")
        private String lastName;
        @Email(message = "User email not is a valid email address")
        @NotNull(message = "User email is required")
        private String email;

        private String keycloakId;
        @NotBlank(message = "User password is required")
        private String password;
}
