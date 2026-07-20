package com.ai.openai.components;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class PromptTemplates {

    public Resource userPrompt() {
        return new ClassPathResource("promptTemplates/userPromptTemplate.st");
    }

    public Resource systemPrompt() {
        return new ClassPathResource("promptTemplates/systemPrompt.st");
    }
}