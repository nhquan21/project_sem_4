package com.cinema.seatsservice.infrastructure.presistence.mapper;

import com.cinema.seatsservice.infrastructure.presistence.SeatsEntity;
import com.cinema.seatsservice.infrastructure.presistence.dto.SeatsResponse;
import com.cinema.seatsservice.infrastructure.presistence.dto.SeatsRequest;
import com.cinema.seatsservice.model.Seats;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SeatsMapper {
    Seats toSeats(SeatsEntity seatsEntity);
    SeatsEntity toSeatsEntity(Seats seats);

    Seats toDomain(SeatsRequest request);

    SeatsResponse toSeatsResponse(Seats seats);
}
