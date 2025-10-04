package com.cinema.paymentservice.infrastructure.persistence;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEvent {
    private Long bookingId;
    private String status; // PAYMENT_SUCCESS, PAYMENT_FAILED
}
