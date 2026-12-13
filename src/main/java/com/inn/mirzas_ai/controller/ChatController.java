package com.inn.mirzas_ai.controller;

import com.inn.mirzas_ai.config.SystemPromptConfig;
import com.inn.mirzas_ai.dto.ChatWithUserDTO;
import com.inn.mirzas_ai.model.Conversations;
import com.inn.mirzas_ai.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/chatApi")
public class ChatController {

    private final ChatService chatService;

    private final ChatClient chatClient;

    public ChatController(ChatService chatService,ChatClient.Builder builder){
        this.chatClient=builder.build();
        this.chatService=chatService;
    }

    @PostMapping("/promptWithChat")
    public Flux<String> chatWithAI(@RequestBody ChatWithUserDTO chatWithUserDTO){
        return this.chatService.chatWithAI(chatWithUserDTO.content(),chatWithUserDTO.userId(),chatWithUserDTO.conversationId());
    }

    @GetMapping("/chatWithMirzaTrial")
    public String chatWithMirzaTrial(@RequestParam("chat") String chat){
        return this.chatClient.prompt()
                .system(SystemPromptConfig.DEFAULT_SYSTEM_PROMPT)
                .user(chat)
                .call()
                .content();
    }

    @GetMapping("/getAllChatByUserId")
    public List<Conversations> getAllChatByUserId(@RequestParam("userId") UUID userId){
        return this.chatService.getAllTheChat(userId);
    }
}


