package com.example.demo.repository

import com.example.demo.models.Users
import org.babyfish.jimmer.spring.repository.KRepository

/**
 * @author Nyxcirea
 * @date 2026/2/24
 * @description: TODO
 */
interface UserRepository : KRepository<Users, Long> {
}