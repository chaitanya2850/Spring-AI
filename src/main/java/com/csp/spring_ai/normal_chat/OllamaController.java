package com.csp.spring_ai.normal_chat;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ollama")
public class OllamaController{
    ChatClient chatClient;

    public OllamaController(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    @GetMapping("/chat")
    public String ollamaChat(){
        return chatClient.prompt().
                user("Hii please tell me an interesting fact about Java!!").
                call().
                content();
    }
    
    @GetMapping("/stream")
    public Flux<String> ollamaStream(){
        return chatClient.prompt()
                .user("I will be visiting Sangli today , can you tell me top 10 places I must visit there??")
                .stream()
                .content();
    }
}
