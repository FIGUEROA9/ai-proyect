package com.aiknowledge.assistant.provider;

import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class FakeLLMProvider implements LLMProvider {

    @Override
    public String generate(List<ChatMessage> messages, double temperature, double topP, int maxTokens) {
        ChatMessage lastMessage = messages.get(messages.size() - 1);
        return "[Respuesta simulada] Me preguntaste: " + lastMessage.content();
    }
}