package com.cinema.bookingseatsservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import java.util.List;

@Data
public class BookingSeats {
    private Long bookingId;
    private Long showtimeId;
    private List<Long> seatIds;
    private BigDecimal price;

}
