package com.aiknowledge.assistant.provider;

import java.util.List;

public interface LLMProvider {

    String generate(List<ChatMessage> messages, double temperature, double topP, int maxTokens);
}