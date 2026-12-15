package com.csp.spring_ai.structured_output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StructuredOutputController {

    ChatClient chatClient;

    public StructuredOutputController(ChatClient.Builder builder){
        chatClient = builder.build();
    }
    @GetMapping("/unstructured")
    public String unstructured(){
        return chatClient
                .prompt()
                .user("Tell me Top 10 tourist spots in India!!")
                .call()
                .content();
    }

    @GetMapping("/structured")
    public TouristSpots structured() {
        return chatClient
                .prompt()
                .user("Tell me Top 10 tourist spots in India along with their description!!")
                .call()
                .entity(TouristSpots.class);
    }
}
