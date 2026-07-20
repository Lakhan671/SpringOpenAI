package com.ai.openai.services;

import com.ai.openai.utils.PromptUtils;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class OpenAIService {
    private final ChatClient chatClient;
    public String ask(String prompt) {
        log.info("Received chat request.");
        log.debug("User Prompt: {}", prompt);
        try {

            //default
           /* return chatClient.prompt()
                    .user(prompt)
                    .call()
                    .content();*/

            //system prompt
            String response = chatClient
                    .prompt()
                    // No need to set the system prompt here if a default system prompt is already configured in the ChatClient.Builder.
                    // If specified here, it will override the default system prompt.
                    // .system(PromptUtils.SYSTEM_PMT)

                    .user(prompt)
                    .call()
                    .content();

            log.info("AI response generated successfully.");
            log.debug("AI Response: {}", response);

            return response;

        } catch (Exception ex) {
            log.error("Error while generating AI response.", ex);
            throw new RuntimeException("Failed to generate AI response.", ex);
        }
    }
}