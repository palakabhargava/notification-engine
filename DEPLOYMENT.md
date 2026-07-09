# Notification Engine Deployment Guide

## Deployment Options

Notification Engine supports multiple deployment methods.

- Local Development
- Executable JAR
- Docker

---

# Local Development

Requirements

- Java 17+
- Maven
- PostgreSQL
- Kafka

Run

```bash
mvn spring-boot:run
```

---

# JAR Deployment

Build

```bash
mvn clean package
```

Run

```bash
java -jar target/notification-engine.jar
```

---

# Docker Deployment

Build

```bash
docker build -t notification-engine .
```

Run

```bash
docker run -p 8082:8082 notification-engine
```

---

# Environment Variables

| Variable | Description |
|----------|-------------|
| SERVER_PORT | Server port |
| DATABASE_URL | PostgreSQL URL |
| DATABASE_USERNAME | Database username |
| DATABASE_PASSWORD | Database password |
| KAFKA_BOOTSTRAP_SERVERS | Kafka server |

---

# Health Check

```
GET /actuator/health
```

Expected

```json
{
  "status":"UP"
}
```

---

# Verify Deployment

Open

```
http://localhost:8082/swagger-ui.html
```

If Swagger loads successfully, the Notification Engine is ready.