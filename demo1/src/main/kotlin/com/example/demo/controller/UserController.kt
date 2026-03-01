package com.example.demo.controller

import com.example.demo.common.ApiRes
import com.example.demo.models.Users
import com.example.demo.models.req.UserLogin
import com.example.demo.service.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.servlet.http.HttpServletResponse
import org.babyfish.jimmer.client.ApiIgnore
import org.babyfish.jimmer.client.meta.Api
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseCookie
import org.springframework.web.bind.annotation.*

/**
 * @author Nyxcirea
 * @date 2026/2/13
 * @description: 用户模块
 */
@Api
@Tag(name = "用户模块")
@RestController
@RequestMapping("/user")
class UserController(
    private val userService: UserService,
) {

    @ApiIgnore
    @GetMapping("/")
    fun user(): ApiRes<String?> {

        return ApiRes.ok();
    }

    @Api
    @Operation(summary = "获取所有用户")
    @GetMapping("/all")
    fun allUser(): ApiRes<List<Users>> {
        val users = userService.findAllUser()
        return ApiRes.ok(users)
    }

    @Api
    @Operation(summary = "登录")
    @PostMapping("/login")
    fun login(@RequestBody userLogin: UserLogin, response: HttpServletResponse): ApiRes<String?> {
        val token = userService.login(userLogin)
        // 3. 构造安全的 Cookie
        val cookie = ResponseCookie.from("AUTH_TOKEN", token)
            .httpOnly(true)          // 禁止 JS 访问（防 XSS）
//            .secure(true)            // 仅 HTTPS 传输（生产环境必须）
            .sameSite("Lax")         // 防 CSRF（现代浏览器默认 Lax）
            .path("/")               // 所有路径可访问
            .maxAge(60 * 60 * 24)    // 有效期 24 小时（秒）
            .build()

        // 4. 添加到响应头
        response.setHeader(HttpHeaders.SET_COOKIE, cookie.toString())
        return ApiRes.ok()
    }

}
