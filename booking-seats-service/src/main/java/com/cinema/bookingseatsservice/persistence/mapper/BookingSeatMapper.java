package com.cinema.bookingseatsservice.persistence.mapper;


import com.cinema.bookingseatsservice.persistence.BookingSeatEntity;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsRequest;
import com.cinema.bookingseatsservice.persistence.dto.BookingSeatsResponse;
import com.cinema.bookingseatsservice.model.BookingSeats;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookingSeatMapper {

    BookingSeatsResponse toBookingResponse(BookingSeatEntity entity);

    BookingSeatEntity toBookingSeatEntity(BookingSeats booking);

    BookingSeats toBookingSeats(BookingSeatEntity entity);
}
