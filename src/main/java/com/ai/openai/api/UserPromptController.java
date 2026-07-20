package com.ai.openai.api;

import com.ai.openai.components.PromptTemplates;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
@Slf4j
public class UserPromptController {

    private final ChatClient chatClient;
    private final PromptTemplates promptTemplates;

    @GetMapping("/email")
    public String emailResponse(
            @RequestParam String customerName,
            @RequestParam String customerMessage) {

        long startTime = System.currentTimeMillis();

        log.info("Received email generation request. customerName={}", customerName);
        log.debug("Customer message: {}", customerMessage);

        try {

            String response = chatClient.prompt()
                    .system("""
                            You are a professional customer service assistant which helps drafting email
                            responses to improve the productivity of the customer support team
                            """)
                    .user(prompt -> prompt
                            .text(promptTemplates.userPrompt())
                            .param("customerName", customerName)
                            .param("customerMessage", customerMessage))
                    .call()
                    .content();

            log.info("Email generated successfully for customerName={} in {} ms",
                    customerName,
                    System.currentTimeMillis() - startTime);

            log.debug("Generated response: {}", response);

            return response;

        } catch (Exception ex) {
            log.error("Failed to generate email for customerName={}. Error={}",
                    customerName,
                    ex.getMessage(),
                    ex);

            throw ex;
        }
    }
}