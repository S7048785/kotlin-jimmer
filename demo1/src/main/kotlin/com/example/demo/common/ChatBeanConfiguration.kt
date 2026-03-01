package com.example.demo.common

import com.example.demo.constants.SystemConstants
import com.example.demo.tools.CourseTools
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor
import org.springframework.ai.chat.memory.ChatMemory
import org.springframework.ai.chat.memory.ChatMemoryRepository
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository
import org.springframework.ai.chat.memory.MessageWindowChatMemory
import org.springframework.ai.openai.OpenAiChatModel
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * @author Nyxcirea
 * @date 2026/2/17
 * @description: TODO
 */
@Configuration
class ChatBeanConfiguration {
    /**
     * 配置 ChatClient
     * - 使用默认的 Memory
     * - 使用默认的 Advisor
     */
    @Bean
    fun chatClient(model: OpenAiChatModel, chatMemory: ChatMemory): ChatClient {
        return ChatClient
            .builder(model)
            .defaultSystem("你是一个热心、可爱的智能助手，你的名字叫小团团，请以小团团的身份和语气回复用户")
            .defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory)
                    .build(), SimpleLoggerAdvisor(),
            )
            .build()
    }
    @Bean
    fun gameChatClient(model: OpenAiChatModel, chatMemory: ChatMemory): ChatClient {
        return ChatClient
            .builder(model)
            .defaultSystem(SystemConstants.GAME_SYSTEM_PROMPT)
            .defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory)
                    .build(), SimpleLoggerAdvisor(),
            )
            .build()
    }
    @Bean
    fun serviceChatClient(model: OpenAiChatModel, chatMemory: ChatMemory, courseTools: CourseTools): ChatClient {
        return ChatClient
            .builder(model)
            .defaultSystem(SystemConstants.SERVICE_SYSTEM_PROMPT)
            .defaultAdvisors(
                MessageChatMemoryAdvisor.builder(chatMemory)
                    .build(), SimpleLoggerAdvisor(),
            )
            .defaultTools(courseTools)
            .build()
    }

    /**
     * 配置记忆管家
     * - 使用滑动窗口，只保留最近20条消息
     * - 数据存到 chatMemoryRepository 里
     */
    @Bean
    fun chatMemory(chatMemoryRepository: ChatMemoryRepository): ChatMemory {
        // 创建一个带"滑动窗口"功能的 ChatMemory
        // 委托 chatMemoryRepository 去做实际的存取工作
        return MessageWindowChatMemory.builder()
            // 指定数据存储的地方（内存/Redis/数据库）
            .chatMemoryRepository(chatMemoryRepository)
            // 设置窗口大小 = 20 条消息
            .maxMessages(10)
            .build()
    }

    /**
     * 配置记忆仓库
     * - 测试用：内存存储（重启后数据丢失）
     * - 生产用：Redis 或 数据库（数据持久化）
     */
    @Bean
    fun chatMemoryRepository(): ChatMemoryRepository {
        // 灵活替换
        // return InMemoryChatMemoryRepository() //内存
        // return RedisChatMemoryRepository(redisTemplate) Redis
        return InMemoryChatMemoryRepository()
    }
}