package com.cinema.bookingseatsservice.persistence.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class BookingSeatsRequest {
    @NotNull(message = "Booking Seats booking entity is required")
    private Long bookingId;
    @NotNull(message = "Booking Seats showtime_id entity is required")
    private Long showtimeId;
    @NotNull(message = "Booking Seats seats_id entity is required")
    private List<Long> seatIds;

}
