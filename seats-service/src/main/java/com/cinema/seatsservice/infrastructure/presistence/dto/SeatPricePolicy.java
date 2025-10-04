package com.cinema.seatsservice.infrastructure.presistence.dto;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class SeatPricePolicy {

    public BigDecimal getPrice(SeatType seatType) {
        switch (seatType) {
            case VIP:
                return BigDecimal.valueOf(120000); // 120k
            case COUPLE:
                return BigDecimal.valueOf(200000); // 200k
            case NORMAL:
            default:
                return BigDecimal.valueOf(80000);  // 80k
        }
    }
}
