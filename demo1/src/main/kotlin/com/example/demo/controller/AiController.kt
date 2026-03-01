package com.example.demo.controller

import com.example.demo.service.ChatHistoryService
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux

@RequestMapping("/ai")
@RestController
class AiController(
    private val chatClient: ChatClient,   // 直接注入 ChatClient（如果有 @Bean 就用你的，否则用默认的）
    private val chatHistoryService: ChatHistoryService,
    private val gameChatClient: ChatClient,
    private val serviceChatClient: ChatClient,
) {

    @PostMapping("/chat", produces = ["text/html;charset=utf-8"])
    fun chat(prompt: String, chatId: String): Flux<String?> {
        // 保存会话记录
        chatHistoryService.save(chatId, "chat")
        return chatClient.prompt()
            .user(prompt)
            .advisors { it.param(ChatMemory.CONVERSATION_ID, chatId) }

            .stream()
            .content()
    }

    @GetMapping("/game", produces = ["text/html;charset=utf-8"])
    fun game(prompt: String, chatId: String): Flux<String?> {
        // 保存会话记录
//        chatHistoryService.save(chatId, "game")
        return gameChatClient.prompt()
            .user(prompt)
            .advisors { it.param(ChatMemory.CONVERSATION_ID, chatId) }
            .stream()
            .content()
    }

    @GetMapping("/service", produces = ["text/html;charset=utf-8"])
    fun service(prompt: String, chatId: String): String? {
        chatHistoryService.save(chatId, "service")
        return serviceChatClient.prompt()
            .user(prompt)
            .advisors { it.param(ChatMemory.CONVERSATION_ID, chatId) }
            .call()
            .content()
    }
}