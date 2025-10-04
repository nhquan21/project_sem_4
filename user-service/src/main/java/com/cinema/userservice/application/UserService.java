package com.cinema.userservice.application;

import com.cinema.userservice.exception.UserEntityNotFoundException;
import com.cinema.userservice.infrastructure.persistence.UserEntity;
import com.cinema.userservice.infrastructure.persistence.dto.UserRequest;
import com.cinema.userservice.infrastructure.persistence.dto.UserResponse;
import com.cinema.userservice.infrastructure.persistence.mapper.UserMapper;
import com.cinema.userservice.infrastructure.persistence.repository.JpaUserRepository;
import com.cinema.userservice.keycloak.KeycloakService;
import com.cinema.userservice.model.User;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {
    private final JpaUserRepository userRepository;
    private final UserMapper userMapper;
    private final KeycloakService keycloakService;

    @Transactional
    public UserResponse createUser(UserRequest userRequest) {
        // Tạo user trong Keycloak trước
        String keycloakId = keycloakService.createUserInKeycloak(userRequest);

        // Map sang domain model
        var domain = userMapper.toDomain(userRequest);
        domain.setKeycloakId(keycloakId);

        var savedEntity = userRepository.save(userMapper.toUserEntity(domain));
        return userMapper.toUserResponse(userMapper.toUser(savedEntity));
    }

    @Transactional
    public void updateUser(UserRequest userRequest) {
        UserEntity userEntity = userRepository.findByEmail(userRequest.email())
                .orElseThrow(() -> new UserEntityNotFoundException(
                        String.format("Cannot update user:: No user found with the provided email: %s", userRequest.email())
                ));

        User user = userMapper.toDomain(userRequest);
        mergeUser(userEntity, user);
        userRepository.save(userEntity);
    }

    private void mergeUser(UserEntity userEntity, User user) {
        Optional.ofNullable(user.getFirstName())
                .filter(StringUtils::isNotBlank)
                .ifPresent(userEntity::setFirstName);
        Optional.ofNullable(user.getLastName())
                .filter(StringUtils::isNotBlank)
                .ifPresent(userEntity::setLastName);
        Optional.ofNullable(user.getEmail())
                .filter(StringUtils::isNotBlank)
                .ifPresent(userEntity::setEmail);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> findAllUsers() {
        return this.userRepository.findAll()
                .stream()
                .map(this.userMapper::toUser)
                .map(this.userMapper::toUserResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponse findUserById(Long id) {
        var userEntity = this.userRepository.findById(id)
                .orElseThrow(() -> new UserEntityNotFoundException(
                        String.format("No user found with the provided ID: %s", id)));
        return userMapper.toUserResponse(userMapper.toUser(userEntity));
    }

    @Transactional(readOnly = true)
    public boolean existsById(Long id) {
        return this.userRepository.findById(id).isPresent();
    }

    @Transactional
    public void deleteUser(Long id) {
        this.userRepository.deleteById(id);
    }

    @Transactional
    public Boolean existsByKeycloakId(String keycloakId) {
        return this.userRepository.existsByKeycloakId(keycloakId);
    }
}
