# Notification Engine

A reusable real-time notification backend built with **Java and Spring Boot**. The service is designed to receive notification events, persist notification data, and deliver real-time updates to connected clients.

## ✨ Features

- REST APIs for notification management
- Kafka-based notification event processing
- Real-time notifications using WebSocket
- PostgreSQL persistence
- Swagger/OpenAPI API documentation
- Notification retrieval and unread notification APIs
- Notification statistics
- Health monitoring with Spring Boot Actuator
- Docker and Docker Compose support
- Environment-based configuration

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Apache Kafka**
- **WebSocket**
- **PostgreSQL**
- **Spring Validation**
- **Springdoc OpenAPI / Swagger**
- **Spring Boot Actuator**
- **Maven**
- **Docker**

## 🏗️ How It Works

```text
Application
     │
     │ Notification Event
     ▼
REST API
     │
     ▼
Kafka
     │
     ▼
Notification Engine
     │
     ├──────────────► PostgreSQL
     │
     ▼
WebSocket
     │
     ▼
Connected Client
```

The notification engine can receive notification events through its API, process them through Kafka, store notification data in PostgreSQL, and provide real-time updates through WebSocket.

## 🔌 API Examples

### Send Notification Event

```http
POST /api/v1/events/send
```

Example request:

```json
{
  "userId": 101,
  "message": "Order shipped successfully",
  "type": "ORDER",
  "priority": "HIGH",
  "category": "ORDER"
}
```

### Read Notifications

```http
GET /api/v1/notifications
GET /api/v1/notifications/unread
GET /api/v1/notifications/stats
```

### Real-Time Updates

WebSocket topic:

```text
/topic/notifications
```

### Health Check

```http
GET /actuator/health
```

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven
- PostgreSQL
- Apache Kafka

### Run the application

```bash
mvn spring-boot:run
```

The project also includes Docker-related configuration for containerized setup.

## 📖 Documentation

- [Integration Guide](INTEGRATION.md)
- [Deployment Guide](DEPLOYMENT.md)

API documentation is available through Swagger/OpenAPI when the application is running.

## 🎯 Purpose

This project was built as a reusable backend component that can be integrated with different applications requiring notification functionality.

## 📌 Project Status

This is a personal development project focused on learning and implementing backend concepts involving **Spring Boot, REST APIs, event-driven processing, WebSocket communication, database persistence, and service integration**.
