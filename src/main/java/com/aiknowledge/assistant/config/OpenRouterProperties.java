package com.aiknowledge.assistant.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix = "openrouter")
public record OpenRouterProperties(String apiKey, String model, String baseUrl) {

    @Override public String toString () {
        return "OpenRouterProperties[apiKey=***, model=" + model + ", baseUrl=" + baseUrl + "]";
    }
}