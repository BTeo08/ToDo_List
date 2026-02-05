package com.example.todo_list.domain

import kotlinx.serialization.Serializable

@Serializable
data class ToDo(
    val id: String = "",
    val title: String = "",
    val description: String? = null,
    val dateMillis: Long? = null, //novo
    val timeMillis: Long? = null, //novo
    val isCompleted: Boolean = false,
    val ownerId: String = "",
    val createdAt: Long? = null,
    val updatedAt: Long? = null,
)

val Teste = ToDo(
    id = "1",
    title = "Tarefa Teste",
    description = "Demonstração da tarefa",
    isCompleted = false
)
val Teste2 = ToDo(
    id = "2",
    title = "Conferir o CheckBox",
    description = "Tem que aparecer completo",
    isCompleted = true
)