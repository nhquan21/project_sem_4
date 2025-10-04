package com.cinema.userservice.infrastructure.persistence.mapper;

import com.cinema.userservice.infrastructure.persistence.UserEntity;
import com.cinema.userservice.infrastructure.persistence.dto.UserRequest;
import com.cinema.userservice.infrastructure.persistence.dto.UserResponse;
import com.cinema.userservice.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Entity <-> Domain
    User toUser(UserEntity entity);
    UserEntity toUserEntity(User user);

    // Request -> Domain
    User toDomain(UserRequest request);

    // Domain -> Response (ẩn password)

    UserResponse toUserResponse(User user);
}
