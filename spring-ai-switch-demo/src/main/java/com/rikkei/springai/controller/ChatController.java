package com.rikkei.springai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    // ChatClient.Builder được auto-cấu hình đúng theo profile đang active:
    //   - profile "local"  -> ChatClient dùng Ollama (qwen2.5-coder:7b)
    //   - profile "cloud"  -> ChatClient dùng OpenRouter (google/gemini-2.5-flash)
    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    /**
     * GET /api/chat?message=Hello
     * Trả về câu trả lời từ model backend đang được chọn bởi profile.
     */
    @GetMapping
    public String chat(@RequestParam(defaultValue = "Xin chào, bạn có thể giúp tôi không?") String message) {
        return chatClient.prompt(message).call().content();
    }
}