package com.thiago.knnchatbotapi.dto;

import java.util.List;

public record ChatRequest(String message, List<ChatHistoryMessage> history) {

    public ChatRequest {
        history = history == null ? List.of() : List.copyOf(history);
    }
}
