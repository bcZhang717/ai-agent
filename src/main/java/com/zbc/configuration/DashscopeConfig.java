package com.zbc.configuration;

import com.zbc.prompts.LoveAppPrompt;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * SpringAI 配置
 */
@Configuration
public class DashscopeConfig {

    /**
     * 创建 ChatClient 会话客户端
     *
     * @param dashscopeChatModel 阿里云 Dashscope
     * @return ChatClient
     */
    @Bean
    public ChatClient chatClient(ChatModel dashscopeChatModel, ChatMemory chatMemory) {
        return ChatClient.builder(dashscopeChatModel)
                .defaultSystem(LoveAppPrompt.LOVE_APP_PROMPT)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    /**
     * 会话记忆存储(基于内存)
     *
     * @return ChatMemory
     */
    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder() // ChatMemory 的默认实现
                .chatMemoryRepository(new InMemoryChatMemoryRepository()) // 默认也是基于内存存储
                .maxMessages(10) // 最大消息数(默认 20)
                .build();
    }
}
