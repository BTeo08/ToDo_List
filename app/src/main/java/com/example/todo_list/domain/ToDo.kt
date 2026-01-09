package com.example.todo_list.domain

data class ToDo(
    val id: Long,
    val title: String,
    val description: String?,
    val isCompleted: Boolean
)

val Teste = ToDo(
    id = 1,
    title = "Tarefa Teste",
    description = "Demonstração da tarefa",
    isCompleted = false
)
val Teste2 = ToDo(
    id = 1,
    title = "Conferir o CheckBox",
    description = "Tem que aparecer completo",
    isCompleted = true
)