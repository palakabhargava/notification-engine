package com.notification.service;

import com.notification.dto.NotificationEvent;
import com.notification.entity.*;
import com.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import com.notification.dto.NotificationStats;
import java.util.List;
import java.time.LocalDateTime;
import org.springframework.data.jpa.domain.Specification;
import com.notification.specification.NotificationSpecification;

@Service
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationServiceImpl(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @Override
    public Page<Notification> getNotifications(
            int page,
            int size,
            String sortBy,
            String direction) {
            Sort sort = direction.equalsIgnoreCase("asc")
        ? Sort.by(sortBy).ascending()
        : Sort.by(sortBy).descending();

return notificationRepository.findAll(
        PageRequest.of(page, size, sort)
);
    }

   @Override
public List<Notification> getUnreadNotifications() {
    return notificationRepository.findByReadStatusFalse();
}

    @Override
public Notification markAsRead(Long id) {

    Notification notification =
            notificationRepository.findById(id)
                    .orElseThrow();

    notification.setReadStatus(true);

    return notificationRepository.save(notification);
}
    @Override
public String deleteNotification(Long id) {

    notificationRepository.deleteById(id);

    return "Notification deleted successfully.";
}

    @Override
public long getUnreadCount() {
    return notificationRepository.countByReadStatusFalse();
}

   @Override
public List<Notification> searchNotifications(String keyword) {

    return notificationRepository
            .findByMessageContainingIgnoreCase(keyword);
}

   @Override
public List<Notification> getByType(String type) {

    return notificationRepository.findByType(type);
}

    @Override
public List<Notification> getByStatus(boolean status) {

    return notificationRepository.findByReadStatus(status);
}

    @Override
public List<Notification> getByPriority(Priority priority) {

    return notificationRepository.findByPriority(priority);
}

   @Override
public List<Notification> getByCategory(Category category) {

    return notificationRepository.findByCategory(category);
}

   @Override
public List<Notification> getBroadcastNotifications() {

    return notificationRepository.findByBroadcastTrue();
}

  @Override
public List<Notification> getUserNotifications(Long userId) {

    return notificationRepository.findByUserId(userId);
}

    @Override
public List<Notification> getUserUnreadNotifications(Long userId) {

    return notificationRepository
            .findByUserIdAndReadStatusFalse(userId);
}
    @Override
public long getUnreadUserCount(Long userId) {

    return notificationRepository
            .countByUserIdAndReadStatusFalse(userId);
}
    @Override
public List<Notification> filterByDate(LocalDateTime start, LocalDateTime end) {
        return notificationRepository
                .findByCreatedAtBetween(start, end);
    }
    
    @Override
    public List<Notification> getRecentNotifications(int limit) {
        return notificationRepository
                .findAllByOrderByCreatedAtDesc(
                        PageRequest.of(0, limit)
                );
    }
    
    @Override
    public NotificationStats getStatistics() {
        NotificationStats stats = new NotificationStats();

        stats.setTotal(notificationRepository.count());

        stats.setRead(notificationRepository.countByReadStatus(true));

        stats.setUnread(notificationRepository.countByReadStatus(false));

        stats.setHighPriority(
                notificationRepository.countByPriority(Priority.HIGH));

        stats.setMediumPriority(
                notificationRepository.countByPriority(Priority.MEDIUM));

        stats.setLowPriority(
                notificationRepository.countByPriority(Priority.LOW));

        stats.setOrderNotifications(
                notificationRepository.countByCategory(Category.ORDER));

        stats.setPaymentNotifications(
                notificationRepository.countByCategory(Category.PAYMENT));

        stats.setSystemNotifications(
                notificationRepository.countByCategory(Category.SYSTEM));

        stats.setSecurityNotifications(
                notificationRepository.countByCategory(Category.SECURITY));

        stats.setUserNotifications(
                notificationRepository.countByCategory(Category.USER));

        stats.setPromotionNotifications(
                notificationRepository.countByCategory(Category.PROMOTION));

        return stats;
    }
    
    @Override
    public String deleteReadNotifications() {
        int deleted = notificationRepository.deleteAllReadNotifications();

        return deleted + " read notifications deleted successfully.";
    }
    
    @Override
    public String markSelectedAsRead(List<Long> ids) {
        int updated = notificationRepository.markSelectedAsRead(ids);

        return updated + " notifications marked as read.";
    }

    @Override
public String markAllAsRead() {

    int updated = notificationRepository.markAllAsRead();

    return updated + " notifications marked as read.";
}
@Override
public String deleteSelected(List<Long> ids) {

    notificationRepository.deleteByIdIn(ids);

    return ids.size() + " notifications deleted successfully.";
}
@Override
public void sendNotification(NotificationEvent event) {

    // we'll implement this properly later
}

@Override
public Page<Notification> advancedSearch(
        String keyword,
        String type,
        Boolean read,
        int page,
        int size) {

    Specification<Notification> spec =
            Specification.where(
                    NotificationSpecification.hasKeyword(keyword))
            .and(NotificationSpecification.hasType(type))
            .and(NotificationSpecification.hasReadStatus(read));

    return notificationRepository.findAll(
            spec,
            PageRequest.of(page, size)
    );
}
}