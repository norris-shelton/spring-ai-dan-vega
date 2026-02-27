package com.javaninja.springai.openai.chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

/**
 *
 * @author norris.shelton
 */
@Service
public class AiChatService {

    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder chatClientBuilder) {
        chatClient = chatClientBuilder.build();
    }

    public String generate(String message) {
        return chatClient.prompt(message).call().content();
    }
}
