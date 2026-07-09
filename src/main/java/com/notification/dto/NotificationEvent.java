package com.notification.dto;

import com.notification.entity.Category;
import com.notification.entity.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Notification event sent to Kafka")
public class NotificationEvent {

    @NotBlank(message = "Type cannot be empty")
    @Schema(
    description = "Notification type",
    example = "EMAIL"
)
    private String type;

    @NotBlank(message = "Message cannot be empty")
    @Size(max = 1000, message = "Message cannot exceed 1000 characters")
    @Schema(
    description = "Notification message",
    example = "Order placed successfully"
)
    private String message;
    private Priority priority;
    private Category category;
    private Long userId;
    private boolean broadcast;

    public NotificationEvent() {
    }

    public NotificationEvent(String type, String message,
                             Priority priority,
                             Category category,
                             Long userId,
                             boolean broadcast) {
        this.type = type;
        this.message = message;
        this.priority = priority;
        this.category = category;
        this.userId = userId;
        this.broadcast = broadcast;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
    public boolean isBroadcast() {
        return broadcast;
    }
    
    public void setBroadcast(boolean broadcast) {
        this.broadcast = broadcast;
    }

}