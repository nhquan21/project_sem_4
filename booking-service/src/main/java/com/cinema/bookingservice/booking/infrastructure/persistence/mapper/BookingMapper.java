package com.cinema.bookingservice.booking.infrastructure.persistence.mapper;

import com.cinema.bookingservice.booking.infrastructure.persistence.BookingEntity;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.BookingRequest;
import com.cinema.bookingservice.booking.infrastructure.persistence.dto.BookingResponse;
import com.cinema.bookingservice.booking.model.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    Booking toBooking(BookingEntity bookingEntity);

    @Mapping(source = "id",target = "id")
    @Mapping(source = "status",target = "status")
    @Mapping(source = "totalPrice",target = "totalPrice")
    @Mapping(source = "confirmationCode",target = "confirmationCode")
    @Mapping(source = "userId",target = "userId")
    @Mapping(source = "showtimeId",target = "showtimeId")
    BookingEntity toBookingEntity(Booking booking);

    Booking toDomain(BookingRequest request);

    BookingResponse toResponse(Booking booking);


}
