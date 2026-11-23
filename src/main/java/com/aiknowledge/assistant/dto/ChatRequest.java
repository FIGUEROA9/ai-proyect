package com.aiknowledge.assistant.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChatRequest(

        @NotBlank(message = "La pregunta no puede estar vacía")
        @Size(min = 3, max = 2000, message = "La pregunta debe tener entre 3 y 2000 caracteres")
        String question,

        @DecimalMin(value = "0.0", message = "temperature debe ser mayor o igual a 0")
        @DecimalMax(value = "1.5", message = "temperature debe ser menor o igual a 1.5")
        Double temperature,

        @JsonProperty("top_p")
        @DecimalMin(value = "0.0", inclusive = false, message = "top_p debe ser mayor que 0")
        @DecimalMax(value = "1.0", message = "top_p debe ser menor o igual a 1")
        Double topP,

        @JsonProperty("max_tokens")
        @Min(value = 1, message = "max_tokens debe ser al menos 1")
        @Max(value = 2000, message = "max_tokens debe ser como máximo 2000")
        Integer maxTokens
) {

        private static final double DEFAULT_TEMPERATURE = 0.3;
        private static final double DEFAULT_TOP_P = 1.0;
        private static final int DEFAULT_MAX_TOKENS = 300;

    public ChatRequest {
                if (temperature == null) {
                        temperature = DEFAULT_TEMPERATURE;
                }
                if (topP == null) {
                        topP = DEFAULT_TOP_P;
                }
                if (maxTokens == null) {
                        maxTokens = DEFAULT_MAX_TOKENS;
                }
        }
}