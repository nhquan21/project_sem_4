package com.cinema.showtimesservice.intractructure.persistence.mapper;

import com.cinema.showtimesservice.intractructure.persistence.ShowtimeEntity;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeRequest;
import com.cinema.showtimesservice.intractructure.persistence.dto.ShowtimeResponse;
import com.cinema.showtimesservice.model.Showtime;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ShowtimeMapper {

    Showtime toShowtime(ShowtimeEntity entity);
    ShowtimeEntity toShowtimeEntity(Showtime showtime);

    Showtime toDomain(ShowtimeRequest request);

    @Mapping(source = "publicId",target = "publicId")
    @Mapping(source = "startTime",target = "startTime")
    @Mapping(source = "endTime",target = "endTime")
    ShowtimeResponse toShowtimeResponse(Showtime showtime);
}
