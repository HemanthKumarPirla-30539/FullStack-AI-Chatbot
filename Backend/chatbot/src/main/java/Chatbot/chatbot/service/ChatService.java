
package Chatbot.chatbot.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getResponse(String message) {
System.out.println("Sending Api to Gemini");
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}
