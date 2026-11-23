package com.aiknowledge.assistant.controller;

import com.aiknowledge.assistant.dto.HealthResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("ok", "ai-knowledge-assistant", "0.1.0");
    }
}