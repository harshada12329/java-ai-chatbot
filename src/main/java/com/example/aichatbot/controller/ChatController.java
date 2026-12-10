
package com.example.aichatbot.controller;

import com.example.aichatbot.model.ChatRequest;
import com.example.aichatbot.model.ChatResponse;
import com.example.aichatbot.service.ChatService;

import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/")
    public String home() {
        return "Welcome to my Java AI Chatbot!";
    }

    @PostMapping("/chat")
    public ChatResponse chat(@Valid @RequestBody ChatRequest request) {
        String reply = chatService.generateReply(request.getMessage());
        return new ChatResponse(reply);
    }
}
