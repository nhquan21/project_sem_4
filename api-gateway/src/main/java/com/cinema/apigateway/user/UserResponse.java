package com.cinema.apigateway.user;

public record UserResponse (
        String keycloakId,

        String firstName,

        String lastName,

        String email,
        String password
){
}

