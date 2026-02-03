package com.example.todo_list.data

import com.example.todo_list.domain.ToDo
import kotlinx.coroutines.flow.Flow

interface ToDoRepository {
    fun observeTodos(ownerId: String): Flow<List<ToDo>>
    suspend fun addTodo(todo: ToDo): Result<String>
    suspend fun updateTodo(todo: ToDo): Result<Unit>
    suspend fun deleteTodo(id: String, ownerId: String): Result<Unit>
}
