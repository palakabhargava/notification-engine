package com.notification.repository;

import com.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import com.notification.entity.Priority;
import com.notification.entity.Category;
import org.springframework.data.domain.Pageable;

public interface NotificationRepository
        extends JpaRepository<Notification, Long>,
                JpaSpecificationExecutor<Notification> {

    List<Notification> findByReadStatusFalse();
    long countByReadStatusFalse();
     // Search by message (case-insensitive)
    List<Notification> findByMessageContainingIgnoreCase(String keyword);
    List<Notification> findByType(String type);
    List<Notification> findByReadStatus(boolean readStatus);

List<Notification> findByCreatedAtBetween(
        LocalDateTime start,
        LocalDateTime end
);
@Transactional
@Modifying
@Query("UPDATE Notification n SET n.readStatus = true WHERE n.readStatus = false")
int markAllAsRead();
@Transactional
void deleteByIdIn(List<Long> ids);
List<Notification> findByPriority(Priority priority);
List<Notification> findByCategory(Category category);
List<Notification> findByUserId(Long userId);

List<Notification> findByUserIdAndReadStatusFalse(Long userId);

long countByUserIdAndReadStatusFalse(Long userId);
List<Notification> findByBroadcastTrue();
long count();

long countByReadStatus(boolean readStatus);

long countByPriority(com.notification.entity.Priority priority);

long countByCategory(com.notification.entity.Category category);

List<Notification> findAllByOrderByCreatedAtDesc(Pageable pageable);
@Transactional
@Modifying
@Query("DELETE FROM Notification n WHERE n.readStatus = true")
int deleteAllReadNotifications();
@Transactional
@Modifying
@Query("UPDATE Notification n SET n.readStatus = true WHERE n.id IN :ids")
int markSelectedAsRead(List<Long> ids);
}