package com.example.notification.service;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.stereotype.Service;

import com.example.notification.dto.PaymentEvent;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class NotificationService {
	private final AtomicReference<PaymentEvent> latestEvent = new AtomicReference<>();
    private final Map<Long, PaymentEvent> eventsByOrderId = new ConcurrentHashMap<>();

    public void sendPaymentNotification(PaymentEvent event) {
        if (event == null) {
            return;
        }

        latestEvent.set(event);
        if (event.getOrderId() != null) {
            eventsByOrderId.put(event.getOrderId(), event);
        }

        if ("SUCCESS".equalsIgnoreCase(event.getStatus())) {
            log.info("NOTIFICATION SENT: Payment successful for Order ID {} (Payment ID: {})",
                    event.getOrderId(), event.getPaymentId());
        } else {
            log.warn("NOTIFICATION SENT: Payment failed for Order ID {} (Payment ID: {})",
                    event.getOrderId(), event.getPaymentId());
        }
    }

    public Optional<PaymentEvent> getStatus(Long orderId) {
        if (orderId != null) {
            return Optional.ofNullable(eventsByOrderId.get(orderId));
        }
        return Optional.ofNullable(latestEvent.get());
    }
}
