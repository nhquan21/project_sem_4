package com.cinema.bookingservice.booking.paymentClient;

import com.cinema.bookingservice.booking.application.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PaymentEventConsumer {

    private final BookingService bookingService;

    @KafkaListener(topics = "payment-events", groupId = "booking-service")
    public void consume(Map<String,Object> event) {
        Long bookingId = Long.valueOf(event.get("bookingId").toString());
        String status = event.get("status").toString();

        if ("PAYMENT_SUCCESS".equals(status)) {
            bookingService.confirmBooking(bookingId);
        } else if ("PAYMENT_FAILED".equals(status)) {
            bookingService.cancelBooking(bookingId);
        }
    }
}
