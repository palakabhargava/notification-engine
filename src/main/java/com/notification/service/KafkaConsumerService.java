package com.notification.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.dto.NotificationEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private WebSocketNotificationService webSocketNotificationService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "notification-events", groupId = "notification-group")
    public void consume(String message) throws Exception {

        NotificationEvent event =
                objectMapper.readValue(message, NotificationEvent.class);

        webSocketNotificationService.sendNotification(event);
    }
}