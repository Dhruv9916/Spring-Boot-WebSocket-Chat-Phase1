package com.chat.app.controller;

import com.chat.app.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChatController {

    @MessageMapping("/sendMessage")   // 1️⃣ When client sends a message to /app/sendMessage
    @SendTo("/topic/messages")        // 2️⃣ Broadcast it to all subscribers of /topic/messages
    public ChatMessage sendMessage(ChatMessage message){
        return message; // 3️⃣ Whatever comes in is sent back to all connected clients
    }

    @GetMapping("/chat")  // 4️⃣ Standard HTTP GET request for chat page
    public String chat(){
        return "chat";   // 5️⃣ Returns chat.html (Thymeleaf or template)
    }
}
