package com.ai.openai.api;

import com.ai.openai.services.OpenAIService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class ChatController {
    private final OpenAIService chatService;
    @GetMapping("/chat")
    public String chatMessage(@RequestParam("msg") String msg) {

        log.info("Received chat request.");
        log.debug("Request Message: {}", msg);

        try {
            String response = chatService.ask(msg);

            log.info("Chat request processed successfully.");
            log.debug("Response: {}", response);

            return response;
        } catch (Exception ex) {
            log.error("Error processing chat request.", ex);
            throw ex;
        }
    }
}