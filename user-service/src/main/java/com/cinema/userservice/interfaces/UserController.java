package com.cinema.userservice.interfaces;

import com.cinema.userservice.application.UserService;
import com.cinema.userservice.infrastructure.persistence.dto.UserRequest;
import com.cinema.userservice.infrastructure.persistence.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;


    @GetMapping
    public ResponseEntity<List<UserResponse>> findAll() {
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest userRequest) {
        System.out.println(userRequest.toString()+"--------------------");
        return ResponseEntity.ok(userService.createUser(userRequest));
    }

    @PutMapping
    public ResponseEntity<Void> updateUser(@RequestBody @Valid UserRequest userRequest) {
        this.userService.updateUser(userRequest);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exists/{id}")
    public ResponseEntity<Boolean> existsById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.userService.existsById(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(this.userService.findUserById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable("id") Long id) {
        this.userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{keycloakId}/validate")
    public ResponseEntity<Boolean> validateKeycloakId(@PathVariable("keycloakId") String keycloakId) {
        return ResponseEntity.ok( userService.existsByKeycloakId(keycloakId));
    }
}
