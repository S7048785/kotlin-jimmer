package com.example.demo.service

import com.example.demo.models.Users
import com.example.demo.models.req.UserLogin

/**
 * @author Nyxcirea
 * @date 2026/2/13
 * @description: TODO
 */
interface UserService {
    fun findAllUser(): List<Users>
    fun login(userLogin: UserLogin): String
}