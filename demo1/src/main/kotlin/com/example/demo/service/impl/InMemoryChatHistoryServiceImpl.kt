package com.example.demo.service.impl

import com.example.demo.service.ChatHistoryService
import org.springframework.stereotype.Service

@Service
class InMemoryChatHistoryServiceImpl : ChatHistoryService {

    /**
     * 聊天记录
     * key:业务类型
     * value:会话ID列表
     */
    private val chatHistory = mutableMapOf<String, MutableList<String>>()

    /**
     * 保存会话记录
     * @param chatId 会话ID
     * @param type 业务类型
     */
    override fun save(chatId: String, type: String) {
        // 使用 computeIfAbsent 方法检查 chatHistory 中是否存在键 type，如果不存在，则为其添加一个空的 mutableListOf() 作为默认值。
        chatHistory.computeIfAbsent(type) { mutableListOf() }
        val chatIds = chatHistory[type]
        if (chatIds!!.contains(chatId)) {
            return
        }
        chatIds.add(chatId)
    }

    /**
     * 获取会话id列表
     * @param type 会话ID
     * @return 聊天记录
     */
    override fun getChatIds(type: String): List<String> = chatHistory[type] ?: emptyList()

    /**
     * 删除聊天记录
     * @param chatId 会话ID
     */
    override fun delete(chatId: String) {
        TODO("Not yet implemented")
    }
}