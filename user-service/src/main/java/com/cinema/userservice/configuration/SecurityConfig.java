package com.cinema.userservice.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // Cho phép public cho validate & create
                        .requestMatchers(
                                "/api/v1/users",
                                "/api/v1/users/{keycloakId}/validate",
                                "/api/v1/users/register").permitAll()
                        // Cho phép các endpoint khác cũng public nếu muốn
                        .requestMatchers("/api/v1/users/**").authenticated()
                )
                .build();
    }
}