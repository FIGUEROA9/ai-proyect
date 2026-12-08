package com.aiknowledge.assistant.service;

import com.aiknowledge.assistant.provider.ChatMessage;
import com.aiknowledge.assistant.provider.LLMProvider;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AssistantService {

    private static final String SYSTEM_PROMPT = """
            Eres AI Knowledge Assistant, un asistente
            educativo especializado en tecnología.

            Responde en español claro.
            Explica los conceptos con ejemplos sencillos.
            Si no tienes suficiente información, indícalo.
            No inventes referencias ni datos.
            """;

    private final LLMProvider llmProvider;

    public AssistantService(LLMProvider llmProvider) {
        this.llmProvider = llmProvider;
    }

    public String ask(String question, double temperature, double topP, int maxTokens) {
        List<ChatMessage> messages = List.of(
                new ChatMessage("system", SYSTEM_PROMPT),
                new ChatMessage("user", question)
        );

        return llmProvider.generate(messages, temperature, topP, maxTokens);
    }
}