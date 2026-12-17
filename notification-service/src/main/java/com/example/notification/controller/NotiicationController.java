package com.example.notification.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.dto.PaymentEvent;
import com.example.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
public class NotiicationController {
	
	private final NotificationService notificationService;

	@PostMapping("/getStatus")
	public ResponseEntity<PaymentEvent> getNotificationStatus(@RequestBody(required = false) PaymentEvent request) {
		
		
		Long orderId = request.getOrderId();
		
		return notificationService.getStatus(orderId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());		
	}
}
