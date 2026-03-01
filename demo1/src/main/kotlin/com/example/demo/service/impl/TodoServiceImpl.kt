package com.example.demo.service.impl

import com.example.demo.dto.TodoInput
import com.example.demo.models.*
import com.example.demo.service.TodoService
import org.babyfish.jimmer.sql.fetcher.Fetcher
import org.babyfish.jimmer.sql.kt.KSqlClient
import org.babyfish.jimmer.sql.kt.ast.expression.eq
import org.babyfish.jimmer.sql.kt.exists
import org.babyfish.jimmer.sql.kt.fetcher.newFetcher
import org.springframework.stereotype.Service

@Service
class TodoServiceImpl(
    private val sqlClient: KSqlClient
) : TodoService {

    override fun addTodo(todoInput: TodoInput): Todos {

        return sqlClient.save(todoInput).modifiedEntity.let {
            Todos {
                todoId = it.todoId
                title = it.title
                completed = it.completed
                userId = it.userId
            }
        }
    }

    override fun findAll(todoItem: Fetcher<Todos>): List<Todos> {
        sqlClient.createQuery(Todos::class) {
            where(table.title eq "标题")
            select(table.fetch(newFetcher(Todos::class).by {
                allScalarFields()
                createdAt(false)
            }))
        }.execute()
        return sqlClient.findAll(todoItem)
    }

    override fun deleteTodo(id: Int) {
        val exists = sqlClient.exists(Todos::class) {
            where(this.table.todoId eq id)
        }
        if (exists) {
            sqlClient.deleteById(Todos::class, id)
        }
    }

    override fun updateTodo(
        id: Int,
        todoInput: TodoInput,
        todoItem: Fetcher<Todos>
    ) {
        sqlClient.createUpdate(Todos::class) {
            set(table.title, todoInput.title)
            set(table.description, todoInput.description)
            set(table.completed, todoInput.completed)
            set(table.priority, todoInput.priority)
            set(table.dueDate, todoInput.dueDate)
            where(table.todoId eq id)
        }.execute()
    }
}
