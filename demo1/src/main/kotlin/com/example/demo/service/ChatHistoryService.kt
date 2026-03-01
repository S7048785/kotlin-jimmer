package com.example.demo.service

/**
 * @author Nyxcirea
 * @date 2026/2/22
 * @description: TODO
 */
interface ChatHistoryService {

    /**
     * 保存会话记录
     * @param chatId 会话ID
     * @param type 业务类型
     */
    fun save(chatId: String, type: String)

    /**
     * 获取会话id列表
     * @param type 会话ID
     * @return 聊天记录
     */
    fun getChatIds(type: String): List<String>

    /**
     * 删除聊天记录
     * @param chatId 会话ID
     */
    fun delete(chatId: String)
}