package com.example.notification.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.example.notification.NotificationServiceApplication;
import com.example.notification.dto.PaymentEvent;
import com.example.notification.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentNotificationConsumer {

    private final NotificationService notificationService;

    private final NotificationServiceApplication notificationServiceApplication;



		
    @KafkaListener(
			topics = "${app.kafka.topics.payment-completed}",
			groupId = "${spring.kafka.consumer.group-id}"
		)
	public void handlePaymentCompleted(PaymentEvent event) {
		log.info("Notifcation Service Received payment event : orderId = {}, status = {} , eventType={}", event.getOrderId(), event.getStatus(), event.getEventType());
		
		log.info("notification starting here ");
//		if("SUCCESS".equals(event.getStatus())) {
//			log.info("NOTIFICATIPON SENT : foroid ", event.getOrderId());
//		} else {
//			log.warn("NOTIFICATION SENT : Payment failded ");
//		}
		
		notificationService.sendPaymentNotification(event);
	}
}
