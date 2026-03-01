package com.example.demo.models

import org.babyfish.jimmer.sql.*
import java.time.LocalDateTime

/**
 * Entity for table "users"
 */
@Entity
interface Users {

    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY
    )
    val userId: Int

    @Key
    val username: String

    val password: String

    val email: String?

    val createdAt: LocalDateTime?
}

