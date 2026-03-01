package com.example.demo.controller

import com.example.demo.common.ApiRes
import com.example.demo.dto.TodoInput
import com.example.demo.models.Todos
import com.example.demo.models.by
import com.example.demo.service.TodoService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.babyfish.jimmer.client.ApiIgnore
import org.babyfish.jimmer.client.FetchBy
import org.babyfish.jimmer.client.meta.Api
import org.babyfish.jimmer.sql.kt.fetcher.newFetcher
import org.springframework.web.bind.annotation.*

/**
 * @author Nyxcirea
 * @date 2026/2/13
 * @description: TODO
 */
@Api
@Tag(name = "待办模块")
@RestController
@RequestMapping("/todo")
class TodoController(
    private val todoService: TodoService
) {
    @ApiIgnore
    @GetMapping("/")
    fun todo(): ApiRes<String?> {
        return ApiRes.ok()
    }

    @Api
    @GetMapping("/all")
    fun findAll(): ApiRes<List<@FetchBy("TodoItem") Todos>> {
        val todos = todoService.findAll(TodoItem)
        return ApiRes.ok(todos)
    }

    @Api
    @Operation(summary = "添加待办事项")
    @PostMapping("/")
    fun addTodo(@RequestBody todoInput: TodoInput): ApiRes<@FetchBy("TodoItem") Todos> {
        val todo = todoService.addTodo(todoInput)
        return ApiRes.ok(todo)
    }

    @Api
    @Operation(summary = "删除待办事项")
    @DeleteMapping("/{id}")
    fun deleteTodo(@PathVariable id: Int): ApiRes<String?> {
        todoService.deleteTodo(id)
        return ApiRes.ok()
    }

    @Api
    @Operation(summary = "更新待办事项")
    @PutMapping("/{id}")
    fun updateTodo(@PathVariable id: Int, @RequestBody todoInput: TodoInput) {
        todoService.updateTodo(id, todoInput, TodoItem)
    }


    companion object {
        private val TodoItem =
            newFetcher(Todos::class).by {
                allScalarFields()
                createdAt(false)
                updatedAt(false)
                userId(false)
            }
    }
}