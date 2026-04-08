package com.prashant.chatbot.Controller;


import com.prashant.chatbot.Entity.MessageRequest;
import com.prashant.chatbot.Service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping
    public String handleMessage(@RequestBody MessageRequest request) {
        String message = request.getMessage();

        // LOGGING
        System.out.println("Received message: " + message);

        return chatService.getReply(message);
    }
}
