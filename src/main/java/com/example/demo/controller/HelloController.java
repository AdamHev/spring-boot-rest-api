package com.example.demo.controller;

import com.example.demo.domain.Mood;
import com.example.demo.dto.HelloResponse;
import com.example.demo.service.HelloService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public HelloResponse hello(
            @RequestParam(defaultValue = "World") String name,
            @RequestParam(defaultValue = "FRIENDLY") Mood mood
    ) {
        return helloService.sayHello(name, mood);
    }
}
