package com.thiago.knnchatbotapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ChatHistoryMessage(Role role, String text) {

    public ChatHistoryMessage {
        if (role == null || text == null || text.isBlank() || text.length() > 4000) {
            throw new IllegalArgumentException("Cada mensagem do histórico precisa de um autor e um texto de até 4000 caracteres.");
        }
    }

    public enum Role {
        @JsonProperty("visitor") VISITOR,
        @JsonProperty("bot") BOT
    }
}
