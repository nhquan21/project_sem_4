package com.cinema.hallsservice.infrastructure.persistence.mapper;

import com.cinema.hallsservice.infrastructure.persistence.HallsEntity;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsRequest;
import com.cinema.hallsservice.infrastructure.persistence.dto.HallsResponse;
import com.cinema.hallsservice.model.Halls;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface HallsMapper {
    Halls toHalls(HallsEntity hallsEntity);
    HallsEntity toHallsEntity(Halls halls);
    @Mapping(source = "name", target = "name")
    @Mapping(source = "capacity", target = "capacity")
    Halls toDomain(HallsRequest request);

    @Mapping(source = "id", target = "id")
    @Mapping(source = "publicId", target = "publicId")
    @Mapping(source = "name", target = "name")
    @Mapping(source = "capacity", target = "capacity")
    HallsResponse toHallsResponse(Halls halls);
}
