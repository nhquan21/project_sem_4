package com.cinema.bookingservice.booking.infrastructure.persistence.dto;

import com.cinema.bookingservice.booking.bookingSeatsClient.BookingSeatsResponse;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class BookingRequest {

    @NotNull(message = "Booking userId is required.")
    private Long userId;

    @NotNull(message = "Booking showtimeId is required.")
    private Long showtimeId;

    // chỉ cần seatIds, không cần client truyền price
    @NotNull(message = "Booking list seatIds is required.")
    private List<Long> seatIds;
}
