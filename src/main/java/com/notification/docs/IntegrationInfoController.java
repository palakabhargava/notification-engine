package com.notification.docs;

import org.springframework.web.bind.annotation.*;
import com.notification.dto.IntegrationStatus;
import java.util.LinkedHashMap;
import java.util.Map;


@RestController
@RequestMapping("/api/v1/integration")
public class IntegrationInfoController {

    @GetMapping
    public Map<String, Object> integrationGuide() {

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("service", "Notification Engine");
        response.put("version", "1.0");

        response.put("description",
                "Portable notification service that can be integrated into any application.");

        response.put("steps", new String[]{
                "1. Publish NotificationEvent to Kafka",
                "2. Notification Engine consumes the event",
                "3. Notification is stored in PostgreSQL",
                "4. WebSocket broadcasts live updates",
                "5. REST APIs provide notification management"
        });

        response.put("swagger",
                "http://localhost:8082/swagger-ui.html");

        return response;
    }
    @GetMapping("/status")
public IntegrationStatus integrationStatus() {

    IntegrationStatus status = new IntegrationStatus();

    status.setDatabaseConnected(true);
    status.setKafkaConfigured(true);
    status.setWebsocketEnabled(true);
    status.setRestApiAvailable(true);

    return status;
}
@GetMapping("/examples")
public Map<String, Object> examples() {

    Map<String, Object> examples = new LinkedHashMap<>();

    examples.put("REST Endpoint",
            "/api/v1/events/send");

    examples.put("Example JSON",
            """
            {
              "userId": 101,
              "message": "Order #1234 has been shipped.",
              "type": "ORDER",
              "priority": "HIGH",
              "category": "ORDER"
            }
            """);

    examples.put("WebSocket Topic",
            "/topic/notifications");

    examples.put("Broadcast Endpoint",
            "/api/v1/notifications/broadcast");

    return examples;
}
}