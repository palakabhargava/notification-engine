package com.notification.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification.dto.NotificationEvent;
import com.notification.service.KafkaProducerService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(
    name = "Event Controller",
    description = "Kafka event publishing APIs"
)
@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final KafkaProducerService producerService;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final Logger logger =
        LoggerFactory.getLogger(EventController.class);

    public EventController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

  @PostMapping("/send")
public String sendEvent(@Valid @RequestBody NotificationEvent event) throws Exception {

    long start = System.currentTimeMillis();

    String json = objectMapper.writeValueAsString(event);

    logger.info("Publishing notification event: {}", json);

    producerService.sendMessage(json);

    logger.info("Kafka send completed in {} ms", (System.currentTimeMillis()-start));

    return "Notification sent successfully";
}
}