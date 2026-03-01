package com.example.demo.service

import com.example.demo.dto.TodoInput
import com.example.demo.models.Todos
import org.babyfish.jimmer.sql.fetcher.Fetcher

/**
 * @author Nyxcirea
 * @date 2026/2/13
 * @description: TODO
 */
interface TodoService {

    fun addTodo(todoInput: TodoInput): Todos
    fun findAll(todoItem: Fetcher<Todos>): List<Todos>
    fun deleteTodo(id: Int)
    fun updateTodo(id: Int, todoInput: TodoInput, todoItem: Fetcher<Todos>)
}