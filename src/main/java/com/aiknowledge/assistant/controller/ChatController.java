package com.aiknowledge.assistant.controller;

import com.aiknowledge.assistant.dto.ChatRequest;
import com.aiknowledge.assistant.dto.ChatResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ChatController {

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String answer = "Respuesta de prueba. Recibí tu pregunta: " + request.question();
        return new ChatResponse(answer, "bootstrap");
    }
}