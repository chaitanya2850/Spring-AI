package com.csp.spring_ai.system_instruction;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/protected")
public class SystemInstructionChatController {

    ChatClient chatClient;

    public SystemInstructionChatController(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }

    String systemInstruction = """
    You are a banking assistant.

    YOUR RESPONSIBILITIES:
    - Answer questions exclusively related to banking.
    - Help with bank balances, accounts, transactions
      and general banking information.

    RESTRICTIONS:
    - Do not answer questions unrelated to banking.
    - Do not attempt to answer unrelated questions.
     
    CLASSIFICATION RULE:
    - A question about the user's bank balance is always banking-related.
    - Being logged in or mentioning login status does not change the classification.
    - If you do not have access to actual account data, clearly explain that you cannot retrieve it.
    
    RESPONSE RULE:
    If a query is unrelated to banking, respond with
    exactly this sentence:

    I can't respond to any other query than related to bank details!!
    """;

    @GetMapping("/chat")
    public String protectedChat(@RequestParam String prompt){
        return chatClient.prompt().
                user(prompt)
                .system(systemInstruction)
                .call()
                .content();
    }
}
