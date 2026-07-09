package com.notification.util;

import com.notification.entity.Priority;

public class PriorityResolver {

    public static Priority resolve(String type) {

        switch (type.toUpperCase()) {

            case "PAYMENT_FAILED":
            case "SECURITY_ALERT":
            case "ORDER_CANCELLED":
                return Priority.HIGH;

            case "ORDER_CREATED":
            case "ORDER_PLACED":
            case "ORDER_UPDATED":
            case "ORDER_SHIPPED":
                return Priority.MEDIUM;

            case "PROMOTION":
            case "WELCOME":
                return Priority.LOW;

            default:
                return Priority.MEDIUM;
        }
    }
}