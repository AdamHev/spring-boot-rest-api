package com.example.demo.service;

import com.example.demo.domain.Mood;
import com.example.demo.dto.HelloResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class HelloService {

    public HelloResponse sayHello(String name, Mood mood) {
        UUID requestId = UUID.randomUUID();

        String message = switch (mood) {
            case FRIENDLY -> "Hello, " + name + "!";
            case FORMAL -> "Good day, " + name + ".";
            case FUNNY -> "Heyyyy " + name + "!";
        };

        return new HelloResponse(requestId, message, mood);
    }
}
