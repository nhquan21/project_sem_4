package com.cinema.bookingseatsservice.persistence.dto;



import java.math.BigDecimal;
import java.util.Date;
import java.util.List;


public record BookingSeatsResponse(
        Long bookingId,
        Long showtimeId,
        Long seatIds,
        BigDecimal price,
        StatusType bookingStatus
) {}
