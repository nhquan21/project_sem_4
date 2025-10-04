package com.cinema.bookingservice.redis;

import com.cinema.bookingservice.booking.application.BookingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisKeyExpirationListener implements MessageListener {

    private final BookingService bookingService;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        String key = message.toString();

        if (key.startsWith("booking:pending:")) {
            Long bookingId = Long.valueOf(key.substring("booking:pending:".length()));
            try {
                bookingService.cancelBooking(bookingId);
                System.out.println("❌ Cancelled expired pending booking: " + bookingId);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
