package com.cinema.bookingservice.booking.model;

import com.cinema.bookingservice.booking.infrastructure.persistence.dto.StatusType;
import lombok.Data;


import java.math.BigDecimal;
import java.util.List;

@Data
public class Booking {
    private Long id;
    private StatusType status;
    private BigDecimal totalPrice;
    private String confirmationCode;
    private Long userId;
    private Long showtimeId;

}
