package com.example.demo.dto;

import com.example.demo.domain.Mood;

import java.util.UUID;

public class HelloResponse {
    private final UUID requestId;
    private final String message;
    private final Mood mood;

    public HelloResponse(UUID requestId, String message, Mood mood) {
        this.requestId = requestId;
        this.message = message;
        this.mood = mood;
    }
    //GETTERS
    public UUID getRequestId() { return requestId; }
    public String getMessage() { return message; }
    public Mood getMood() { return mood; }
}
