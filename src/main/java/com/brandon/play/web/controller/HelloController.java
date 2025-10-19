package com.brandon.play.web.controller;

import com.brandon.play.domain.service.BrandonPlayAiService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final String plataform;
    private final BrandonPlayAiService aiService;

    public HelloController(@Value("${spring.application.name}") String plataform, BrandonPlayAiService aiService) {
        this.plataform = plataform;
        this.aiService = aiService;
    }

    @GetMapping("/hello")
    public String hello() {
        return this.aiService.generateGreeting(plataform);
    }
}
