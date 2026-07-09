package com.notification.specification;

import com.notification.entity.Notification;
import org.springframework.data.jpa.domain.Specification;

public class NotificationSpecification {

    public static Specification<Notification> hasKeyword(String keyword) {

        return (root, query, cb) ->
                keyword == null || keyword.isBlank()
                        ? null
                        : cb.like(
                                cb.lower(root.get("message")),
                                "%" + keyword.toLowerCase() + "%"
                        );
    }

    public static Specification<Notification> hasType(String type) {

        return (root, query, cb) ->
                type == null || type.isBlank()
                        ? null
                        : cb.equal(root.get("type"), type);
    }

    public static Specification<Notification> hasReadStatus(Boolean read) {

        return (root, query, cb) ->
                read == null
                        ? null
                        : cb.equal(root.get("readStatus"), read);
    }
}