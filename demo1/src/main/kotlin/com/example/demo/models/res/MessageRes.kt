package com.example.demo.models.res

import org.springframework.ai.chat.messages.Message
import org.springframework.ai.chat.messages.MessageType

/**
 * @author Nyxcirea
 * @date 2026/2/22
 * @description: TODO
 */
data class MessageRes(
    val role: String,
    val content: String
) {
    companion object {
        fun from(message: Message): MessageRes {
            val role = when (message.messageType) {
                MessageType.USER -> "user"
                MessageType.ASSISTANT -> "assistant"
                else -> throw IllegalArgumentException("Invalid message type: ${message.messageType}")
            }
            return MessageRes(role, message.text)
        }
    }
}
