package com.ai.openai.config;



import com.ai.openai.advisors.TokenUsageAuditAdvisor;
import com.ai.openai.services.OpenAIService;
import com.ai.openai.utils.PromptUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenAIConfig {
    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder) {
        return chatClientBuilder
                .defaultAdvisors(List.of(new TokenUsageAuditAdvisor(), new SimpleLoggerAdvisor()))
                .defaultSystem(PromptUtils.SYSTEM_PMT).defaultUser(PromptUtils.DEFAULT_USER).build();

    }

}