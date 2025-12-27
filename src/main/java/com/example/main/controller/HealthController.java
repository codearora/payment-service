package com.example.main.controller;

import java.time.Instant;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/")
    public Map<String, Object> healthCheck() {
        return Map.of(
                "status", "HEALTHY",
                "current_time", Instant.now().toString());
    }
}
