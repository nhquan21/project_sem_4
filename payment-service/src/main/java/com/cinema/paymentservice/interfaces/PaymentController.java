package com.cinema.paymentservice.interfaces;

import com.cinema.paymentservice.application.VnPayService;
import com.cinema.paymentservice.infrastructure.persistence.PaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final VnPayService vnPayService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    // Tạo link thanh toán VNPAY
    @PostMapping("/create")
    public ResponseEntity<?> createPayment(@RequestBody Map<String, Object> body) {
        Long bookingId = Long.valueOf(body.get("bookingId").toString());
        Long amount = Long.valueOf(body.get("amount").toString());

        String paymentUrl = vnPayService.createPaymentUrl(bookingId, amount);
        return ResponseEntity.ok(Map.of("paymentUrl", paymentUrl));
    }

    // VNPAY sẽ gọi về URL này sau khi thanh toán
    @GetMapping("/vnpay/return")
    public ResponseEntity<?> paymentReturn(@RequestParam Map<String, String> params) {
        String responseCode = params.get("vnp_ResponseCode");
        Long bookingId = Long.valueOf(params.get("vnp_TxnRef"));

        if ("00".equals(responseCode)) {
            // Thanh toán thành công
            kafkaTemplate.send("payment-events", new PaymentEvent(bookingId, "PAYMENT_SUCCESS"));
            return ResponseEntity.ok(Map.of("status", "PAYMENT_SUCCESS", "bookingId", bookingId));
        } else {
            // Thanh toán thất bại
            kafkaTemplate.send("payment-events", new PaymentEvent(bookingId, "PAYMENT_FAILED"));
            return ResponseEntity.ok(Map.of("status", "PAYMENT_FAILED", "bookingId", bookingId));
        }
    }
}
