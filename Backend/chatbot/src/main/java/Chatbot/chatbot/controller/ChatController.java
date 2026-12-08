
package Chatbot.chatbot.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;
import Chatbot.chatbot.service.ChatService;

@RestController
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
    @GetMapping("/test")
    public String test() {
        System.out.println("Test endpoint called");
        return "Backend is working";
    }
    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {

        String message = request.get("message");

        String response = chatService.getResponse(message);
System.out.println("Message Recieved");
        return Map.of("response", response);
    }
}
