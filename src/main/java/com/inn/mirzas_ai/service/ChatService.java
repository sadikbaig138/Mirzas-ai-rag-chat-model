package com.inn.mirzas_ai.service;

import com.inn.mirzas_ai.config.SystemPromptConfig;
import com.inn.mirzas_ai.model.Conversations;
import com.inn.mirzas_ai.repository.ConversationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    private Logger logger= LoggerFactory.getLogger(ChatService.class);
    private final ChatClient chatClient;

    private ChatMemory chatMemory;

    private final ConversationRepository conversationRepository;

    public ChatService(ChatClient.Builder builder,ChatMemory chatMemory, ConversationRepository repository){
        this.chatClient=builder.defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
        this.conversationRepository=repository;
    }
    public Flux<String> chatWithAI(String content, UUID userid,Long conversationId){
        logger.info("chatWithAi {}",userid);
        if(conversationId==null) {
            Conversations conversations = new Conversations();
            conversations.setTitle(content);
            conversations.setUserInfo(userid);
            logger.info("chatWithAi Obj{}", conversations);
            conversations = this.conversationRepository.save(conversations);
            conversationId=conversations.getId();
        }
        final Long finalConversationId=conversationId;
        return this.chatClient.prompt()
                .system(SystemPromptConfig.DEFAULT_SYSTEM_PROMPT)
                .user(content)
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,finalConversationId))
                .stream()
                .content();
    }

    public List<Conversations> getAllTheChat(UUID userId){
        return this.conversationRepository.findAllByUserInfo(userId);
    }
}
