package com.cinema.notificationservice.listener;

import com.cinema.notificationservice.util.QrUtil;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@Component
public class BookingEventsListener {

    @KafkaListener(topics = "booking-events", groupId = "notification-group")
    public void onBookingEvent(Object payloadObj) {
        // payload deserialized to Map by JsonDeserializer
        if (!(payloadObj instanceof Map<?,?>)) return;
        Map<String, Object> payload = (Map<String,Object>) payloadObj;
        String type = (String) payload.get("type");
        if ("BOOKING_CONFIRMED".equals(type)) {
            try {
                Long bookingId = Long.valueOf(payload.get("bookingId").toString());
                String confirmationCode = payload.get("confirmationCode").toString();
                // generate QR PNG bytes
                byte[] png = QrUtil.toPngBytes(confirmationCode, 300, 300);
                Path out = Path.of("/tmp/qr-" + confirmationCode + ".png");
                Files.write(out, png);
                System.out.println("QR saved to " + out.toAbsolutePath());
                // TODO: send email using JavaMailSender (not configured here) - for demo we just write file
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Ignored event type: " + type);
        }
    }
}
