package com.example.demo.models

import org.babyfish.jimmer.sql.*
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Entity for table "todos"
 */
@Entity
interface Todos {

    @Id
    @GeneratedValue(
        strategy = GenerationType.IDENTITY
    )
    val todoId: Int

    val title: String

    val description: String?

    @Column(name = "is_completed")
    val completed: Int?

    // 优先级
    val priority: String?

    // 截止时间
    val dueDate: LocalDate?

    val createdAt: LocalDateTime?

    val updatedAt: LocalDateTime?

    val userId: Int?
}

