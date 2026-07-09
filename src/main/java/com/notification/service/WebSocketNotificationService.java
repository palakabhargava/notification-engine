package com.notification.service;

import com.notification.dto.NotificationEvent;
import com.notification.entity.Notification;
import com.notification.repository.NotificationRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import com.notification.entity.Category;
import com.notification.entity.Priority;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class WebSocketNotificationService {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationRepository notificationRepository;
    private static final Logger logger =
        LoggerFactory.getLogger(WebSocketNotificationService.class);
    public WebSocketNotificationService(
            SimpMessagingTemplate messagingTemplate,
            NotificationRepository notificationRepository) {

        this.messagingTemplate = messagingTemplate;
        this.notificationRepository = notificationRepository;
    }

    public void sendNotification(NotificationEvent event) {

        // Save notification to database
        Notification notification = new Notification();

        notification.setType(event.getType());
        notification.setMessage(event.getMessage());
        notification.setPriority(event.getPriority());
        notification.setCategory(event.getCategory());
        notification.setUserId(event.getUserId());
        notification.setBroadcast(event.isBroadcast());
        notificationRepository.save(notification);

        // Send real-time notification
        messagingTemplate.convertAndSend(
                "/topic/notifications",
                notification
        );

        logger.info("Sending notification to WebSocket: {}", event.getMessage());
    }
}