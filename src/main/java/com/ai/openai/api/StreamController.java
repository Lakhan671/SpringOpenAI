package com.ai.openai.api;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
@RequestMapping("/api")
public class StreamController {

    private final ChatClient chatClient;

    public StreamController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/stream")
    public Flux<String> stream(@RequestParam("message") String message) {

        log.info("Received stream request. Message: {}", message);

        return chatClient.prompt()
                .user(message)
                .stream()
                .content()
                .doOnSubscribe(subscription ->
                        log.info("Started streaming response"))
                .doOnNext(chunk ->
                        log.debug("Received chunk: {}", chunk))
                .doOnComplete(() ->
                        log.info("Streaming completed"))
                .doOnError(error ->
                        log.error("Error while streaming response", error));
    }
}