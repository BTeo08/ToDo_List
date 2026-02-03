package com.example.todo_list.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo_list.data.ToDoRepository
import com.example.todo_list.domain.ToDo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ToDoViewModel @Inject constructor(
    private val repo: ToDoRepository
) : ViewModel() {

    private val _todos = MutableStateFlow<List<ToDo>>(emptyList())
    val todos: StateFlow<List<ToDo>> = _todos.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun observeTodos(ownerId: String) {
        _isLoading.value = true
        repo.observeTodos(ownerId)
            .onEach { list ->
                _todos.value = list
                _isLoading.value = false
            }
            .launchIn(viewModelScope)
    }

    fun addTodo(todo: ToDo, onResult: (Result<String>) -> Unit = {}) {
        viewModelScope.launch {
            val res = repo.addTodo(todo)
            onResult(res)
        }
    }

    fun updateTodo(todo: ToDo, onResult: (Result<Unit>) -> Unit = {}) {
        viewModelScope.launch {
            val res = repo.updateTodo(todo)
            onResult(res)
        }
    }

    fun deleteTodo(id: String, ownerId: String, onResult: (Result<Unit>) -> Unit = {}) {
        viewModelScope.launch {
            val res = repo.deleteTodo(id, ownerId)
            onResult(res)
        }
    }
}
