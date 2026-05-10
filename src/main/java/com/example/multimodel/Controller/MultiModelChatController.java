package com.example.multimodel.Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("multimodel/api")
public class MultiModelChatController {

    private final ChatClient openAiChatClient;
    private final ChatClient ollamaChaClient;

    public MultiModelChatController(@Qualifier("openAiChatClient") ChatClient openAiChatClient,@Qualifier("ollamaChatClient") ChatClient ollamaChaClient){
        this.openAiChatClient=openAiChatClient;
        this.ollamaChaClient=ollamaChaClient;
    }

    @GetMapping("/openai")
    public String openAiChat(@RequestParam("message") String message){
        return openAiChatClient.prompt(message).call().content();
    }

    @GetMapping("/ollama")
    public String ollamaChat(@RequestParam("message") String message){
        return ollamaChaClient.prompt(message).call().content();
    }


}
