package com.ai.openai.api;

import com.ai.openai.services.OpenAIService;
import com.openai.services.blocking.ChatService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class ChatController {
  private  final OpenAIService chatService;
    @GetMapping("/chat")
    public String chatMessage(@RequestParam("msg") String msg){

        return chatService.ask(msg);
    }
}
