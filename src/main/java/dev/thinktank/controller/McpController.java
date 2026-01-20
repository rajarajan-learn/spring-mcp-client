package dev.thinktank.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api")
public class McpController {

    private final ChatClient chatClient;

    public McpController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/chat")
    public String aiChat(@RequestParam String query) {
        return chatClient.prompt()
                .system("You are assistant, Always respond in English")
                .user(query)
                .call()
                .content();
    }

    @GetMapping("/stream")
    public Flux<String> aiStream(@RequestParam String query) {
        return chatClient.prompt()
                .system("You are assistant, Always respond in English")
                .user(query)
                .stream()
                .content();
    }
}
