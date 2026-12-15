package com.csp.spring_ai.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@RestController
public class HealthController {

    private static final String[] MESSAGES = {
            "Everything is running smoothly!",
            "Another successful heartbeat!",
            "Application is alive and kicking!",
            "All systems operational!",
            "Your application is doing just fine!",
            "Spring Boot says hello!"
    };

    @GetMapping("/health")
    public Map<String, Object> healthCheck() {

        int index = ThreadLocalRandom.current()
                .nextInt(MESSAGES.length);

        return Map.of(
                "status", "UP",
                "message", MESSAGES[index],
                "requestId", UUID.randomUUID().toString(),
                "timestamp", LocalDateTime.now()
        );
    }
}
