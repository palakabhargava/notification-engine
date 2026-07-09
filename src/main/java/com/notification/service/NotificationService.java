package com.notification.service;

import com.notification.entity.Notification;
import com.notification.entity.Category;
import com.notification.entity.Priority;
import org.springframework.data.domain.Page;
import com.notification.dto.NotificationStats;
import java.time.LocalDateTime;
import java.util.List;
import com.notification.dto.NotificationEvent;

public interface NotificationService {

    Page<Notification> getNotifications(
            int page,
            int size,
            String sortBy,
            String direction
    );

    List<Notification> getUnreadNotifications();

    Notification markAsRead(Long id);

    String deleteNotification(Long id);

    long getUnreadCount();

    List<Notification> searchNotifications(String keyword);

    List<Notification> getByType(String type);

    List<Notification> getByStatus(boolean status);

    List<Notification> getByPriority(Priority priority);

    List<Notification> getByCategory(Category category);

    List<Notification> getBroadcastNotifications();

    List<Notification> getUserNotifications(Long userId);

    List<Notification> getUserUnreadNotifications(Long userId);

    long getUnreadUserCount(Long userId);

List<Notification> filterByDate(
        LocalDateTime start,
        LocalDateTime end
);

    Page<Notification> advancedSearch(
    String keyword,
    String type,
    Boolean read,
    int page,
    int size
);
List<Notification> getRecentNotifications(int limit);
NotificationStats getStatistics();
String markAllAsRead();
String deleteSelected(List<Long> ids);
String deleteReadNotifications();
String markSelectedAsRead(List<Long> ids);
void sendNotification(NotificationEvent event);
}