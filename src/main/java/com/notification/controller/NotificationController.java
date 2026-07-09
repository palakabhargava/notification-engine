package com.notification.controller;

import com.notification.entity.Notification;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.data.domain.Page;
import com.notification.entity.Priority;
import com.notification.entity.Category;
import com.notification.dto.NotificationStats;
import com.notification.service.NotificationService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

@Tag(
    name = "Notification Controller",
    description = "APIs for managing notifications"
)
@RestController
@RequestMapping("/api/v1/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;

public NotificationController(NotificationService notificationService) {
    this.notificationService = notificationService;
}
    // Get all notifications
   @Operation(
    summary = "Get all notifications",
    description = "Returns paginated notifications with sorting support."
) 
  @GetMapping
public Page<Notification> getNotifications(

        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "createdAt") String sortBy,
        @RequestParam(defaultValue = "desc") String direction

) {

    return notificationService.getNotifications(
            page,
            size,
            sortBy,
            direction
    );
}


    @GetMapping("/unread")
public List<Notification> getUnreadNotifications() {

    return notificationService.getUnreadNotifications();

}

    // Mark notification as read
    @Operation(
    summary = "Mark notification as read",
    description = "Marks a notification as read using its ID."
)
    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {


        return notificationService.markAsRead(id);
    }

    @Operation(
    summary = "Delete notification",
    description = "Deletes a notification by ID."
)   
    @DeleteMapping("/{id}")
public String deleteNotification(@PathVariable Long id) {

    return notificationService.deleteNotification(id);

}
@GetMapping("/unread/count")
public long getUnreadCount() {

    return notificationService.getUnreadCount();

}
@GetMapping("/search")
public List<Notification> searchNotifications(
        @RequestParam String keyword) {

    return notificationService.searchNotifications(keyword);
}
@GetMapping("/type/{type}")
public List<Notification> getByType(
        @PathVariable String type) {

    return notificationService.getByType(type);

}
@GetMapping("/status/{status}")
public List<Notification> getByStatus(
        @PathVariable boolean status) {

    return notificationService.getByStatus(status);
}
@GetMapping("/date")
public List<Notification> filterByDate(

        @RequestParam String start,
        @RequestParam String end

) {

    LocalDateTime startDate =
            LocalDate.parse(start).atStartOfDay();

    LocalDateTime endDate =
            LocalDate.parse(end).atTime(23, 59, 59);

    return notificationService.filterByDate(startDate, endDate);
}
@GetMapping("/advanced-search")
public Page<Notification> advancedSearch(

        @RequestParam(required = false) String keyword,
        @RequestParam(required = false) String type,
        @RequestParam(required = false) Boolean read,

        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size

) {

    return notificationService.advancedSearch(
        keyword,
        type,
        read,
        page,
        size
);
}
@PutMapping("/mark-all-read")
public String markAllAsRead() {

    return notificationService.markAllAsRead();
}
@DeleteMapping("/delete-selected")
public String deleteSelected(@RequestBody List<Long> ids) {

    notificationService.deleteSelected(ids);

    return ids.size() + " notifications deleted successfully.";
}
@GetMapping("/priority/{priority}")
public List<Notification> getByPriority(
        @PathVariable Priority priority) {

    return notificationService.getByPriority(priority);

}
@GetMapping("/category/{category}")
public List<Notification> getByCategory(
        @PathVariable Category category) {

    return notificationService.getByCategory(category);

}
@GetMapping("/user/{userId}")
public List<Notification> getUserNotifications(
        @PathVariable Long userId) {

    return notificationService.getUserNotifications(userId);

}
@GetMapping("/user/{userId}/unread")
public List<Notification> getUserUnreadNotifications(
        @PathVariable Long userId) {

    return notificationService.getUserUnreadNotifications(userId);

}
@GetMapping("/user/{userId}/count")
public long getUnreadCountByUser(
        @PathVariable Long userId) {

    return notificationService.getUnreadUserCount(userId);

}
@GetMapping("/broadcast")
public List<Notification> getBroadcastNotifications() {

    return notificationService.getBroadcastNotifications();

}
@GetMapping("/stats")
public NotificationStats getStatistics() {

    return notificationService.getStatistics();
}
@Operation(summary = "Get notification statistics")
@GetMapping("/recent")
public List<Notification> getRecentNotifications(

        @RequestParam(defaultValue = "10") int limit

) {

    return notificationService.getRecentNotifications(limit);
}
@DeleteMapping("/delete-read")
public String deleteReadNotifications() {

    return notificationService.deleteReadNotifications();

    }
@PutMapping("/read-selected")
public String markSelectedAsRead(
        @RequestBody List<Long> ids) {

    return notificationService.markSelectedAsRead(ids);
}
}