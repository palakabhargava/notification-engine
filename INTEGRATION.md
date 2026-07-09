# Notification Engine Integration Guide

## Overview

Notification Engine is a standalone backend service that provides enterprise-grade notification management for any application.

It supports:

- REST APIs
- Kafka event processing
- WebSocket real-time notifications
- PostgreSQL persistence
- Swagger/OpenAPI documentation

---

## Prerequisites

- Java 17+
- PostgreSQL
- Apache Kafka
- Maven

---

## Step 1 - Configure Environment

Configure the following properties:

- SERVER_PORT
- DATABASE_URL
- DATABASE_USERNAME
- DATABASE_PASSWORD
- KAFKA_BOOTSTRAP_SERVERS

---

## Step 2 - Start Notification Engine

Run:

```bash
mvn spring-boot:run
```

or

```bash
java -jar notification-engine.jar
```

---

## Step 3 - Send Notification Events

Publish notification events to:

```
POST /api/v1/events/send
```

Example payload:

```json
{
  "userId": 101,
  "message": "Order shipped successfully",
  "type": "ORDER",
  "priority": "HIGH",
  "category": "ORDER"
}
```

---

## Step 4 - Read Notifications

Examples:

```
GET /api/v1/notifications
GET /api/v1/notifications/unread
GET /api/v1/notifications/stats
```

---

## Step 5 - Real-Time Updates

Subscribe to the WebSocket topic:

```
/topic/notifications
```

---

## API Documentation

Swagger UI:

```
http://localhost:8082/swagger-ui.html
```

---

## Health Check

```
GET /actuator/health
```

---

## Version

Current API version:

```
v1
```

Future versions will remain backward compatible.