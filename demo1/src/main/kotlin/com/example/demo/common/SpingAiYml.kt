package com.example.demo.common

import jakarta.annotation.PostConstruct
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component

/**
 * @author Nyxcirea
 * @date 2026/2/17
 * @description: TODO
 */
@ConfigurationProperties(prefix = "spring.ai.openai")
@Component
class SpingAiYml {
    lateinit var apiKey: String

    @PostConstruct
    fun init() {
        println("SpingAiYml has been injected successfully. API Key: $apiKey")
    }
}