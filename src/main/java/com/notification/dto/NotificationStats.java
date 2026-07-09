package com.notification.dto;

public class NotificationStats {

    private long total;
    private long unread;
    private long read;
    private long highPriority;
    private long mediumPriority;
    private long lowPriority;
    private long orderNotifications;
    private long paymentNotifications;
    private long systemNotifications;
    private long securityNotifications;
    private long userNotifications;
    private long promotionNotifications;

    public NotificationStats() {}

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public long getUnread() {
        return unread;
    }

    public void setUnread(long unread) {
        this.unread = unread;
    }

    public long getRead() {
        return read;
    }

    public void setRead(long read) {
        this.read = read;
    }

    public long getHighPriority() {
        return highPriority;
    }

    public void setHighPriority(long highPriority) {
        this.highPriority = highPriority;
    }

    public long getMediumPriority() {
        return mediumPriority;
    }

    public void setMediumPriority(long mediumPriority) {
        this.mediumPriority = mediumPriority;
    }

    public long getLowPriority() {
        return lowPriority;
    }

    public void setLowPriority(long lowPriority) {
        this.lowPriority = lowPriority;
    }

    public long getOrderNotifications() {
        return orderNotifications;
    }

    public void setOrderNotifications(long orderNotifications) {
        this.orderNotifications = orderNotifications;
    }

    public long getPaymentNotifications() {
        return paymentNotifications;
    }

    public void setPaymentNotifications(long paymentNotifications) {
        this.paymentNotifications = paymentNotifications;
    }
    public long getSystemNotifications() {
        return systemNotifications;
    }

    public void setSystemNotifications(long systemNotifications) {
        this.systemNotifications = systemNotifications;
    }

    public long getSecurityNotifications() {
        return securityNotifications;
    }

    public void setSecurityNotifications(long securityNotifications) {
        this.securityNotifications = securityNotifications;
    }

    public long getUserNotifications() {
        return userNotifications;
    }

    public void setUserNotifications(long userNotifications) {
        this.userNotifications = userNotifications;
    }

    public long getPromotionNotifications() {
        return promotionNotifications;
    }

    public void setPromotionNotifications(long promotionNotifications) {
        this.promotionNotifications = promotionNotifications;
    }
}
