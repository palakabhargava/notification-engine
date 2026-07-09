package com.notification.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;

    @Column(length = 1000)
    private String message;

    private boolean readStatus = false;

    private LocalDateTime createdAt;
    @Enumerated(EnumType.STRING)
private Priority priority = Priority.MEDIUM;
@Enumerated(EnumType.STRING)
private Category category;
private Long userId;
private boolean broadcast = false;

    public Notification() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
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

    public boolean isReadStatus() {
        return readStatus;
    }

    public void setReadStatus(boolean readStatus) {
        this.readStatus = readStatus;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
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