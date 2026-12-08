package com.aiknowledge.assistant.controller;

import com.aiknowledge.assistant.dto.ChatRequest;
import com.aiknowledge.assistant.dto.ChatResponse;
import com.aiknowledge.assistant.service.AssistantService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.aiknowledge.assistant.config.OpenRouterProperties;

@RestController
@RequestMapping("/api/v1")
public class ChatController {


    private final AssistantService assistantService;
    private final OpenRouterProperties properties;

    public ChatController(AssistantService assistantService , OpenRouterProperties properties ){
        this.assistantService = assistantService;
        this.properties = properties;
    }


    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String answer = assistantService.ask(
                request.question(),
                request.temperature(),
                request.topP(),
                request.maxTokens()
        );

        return new ChatResponse(answer, properties.model());
    }
}

