package com.example.aichatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String generateReply(String message) {

        return "You said: " + message;
    }
}
