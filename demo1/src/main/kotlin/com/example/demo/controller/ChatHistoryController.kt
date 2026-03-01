package com.example.demo.controller

import com.example.demo.models.res.MessageRes
import com.example.demo.service.ChatHistoryService
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * @author Nyxcirea
 * @date 2026/2/22
 * @description: TODO
 */
@RestController
@RequestMapping("/ai/history")
class ChatHistoryController(
    private val chatHistoryRepository: ChatHistoryService,
    private val chatMemory: ChatMemory
) {
    /**
     * 获取会话id列表
     * @param type 会话ID
     * @return 聊天记录
     */
    @GetMapping("/{type}")
    fun getChatIds(@PathVariable type: String) = chatHistoryRepository.getChatIds(type)

    @GetMapping("/{type}/{chatId}")
    fun getChatHistory(
        @PathVariable type: String,
        @PathVariable chatId: String): List<MessageRes> {
        val msgList = chatMemory.get(chatId)
        return msgList.map { MessageRes.from(it) }
    }
}