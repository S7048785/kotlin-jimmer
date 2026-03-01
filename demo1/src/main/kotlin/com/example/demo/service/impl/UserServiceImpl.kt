package com.example.demo.service.impl

import com.example.demo.common.JwtUtil
import com.example.demo.models.Users
import com.example.demo.models.req.UserLogin
import com.example.demo.models.username
import com.example.demo.service.UserService
import org.babyfish.jimmer.sql.kt.KSqlClient
import org.babyfish.jimmer.sql.kt.ast.expression.eq
import org.springframework.stereotype.Service

@Service
class UserServiceImpl(
    private val sqlClient: KSqlClient
) : UserService {

    override fun findAllUser(): List<Users> {
        return sqlClient.entities.findAll(Users::class)
    }

    override fun login(userLogin: UserLogin): String {
        val users = sqlClient.createQuery(Users::class) {
            where(table.username eq userLogin.username)
            select(table)
        }.execute()

        // 会返回第一个满足条件的元素，没找到则返回null
        val user = users.firstOrNull { it.password == userLogin.password }
            ?: throw IllegalArgumentException("用户名或密码错误")

        return JwtUtil.createJwt(user.userId.toString())
    }
}
