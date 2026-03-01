package com.example.demo.models.req

import org.jetbrains.annotations.NotNull

/**
 * @author Nyxcirea
 * @date 2026/2/14
 * @description: 用户登录请求参数
 */
data class UserLogin(
    @field:NotNull
    val username: String,
    @field:NotNull
    val password: String
)
