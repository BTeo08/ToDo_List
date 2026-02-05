package com.example.todo_list.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo_list.data.ToDoRepository
import com.example.todo_list.domain.ToDo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddEditUiState(
    val id: String? = null,
    val title: String = "",
    val description: String? = "",
    val dateMillis: Long? = null,    // ← do seu DatePicker
    val timeMillis: Long? = null
)

@HiltViewModel
class AddEditViewModel @Inject constructor(
    private val toDoRepository: ToDoRepository
): ViewModel(){
    var uiState by mutableStateOf(AddEditUiState())

    fun onDateChange(millis: Long?) {
        uiState = uiState.copy(dateMillis = millis)
    }

    fun onTimeChange(millis: Long?) {  // ← MUDE seu onTimeSelected para retornar millis
        uiState = uiState.copy(timeMillis = millis)
    }

    fun onSave(ownerId: String) {
        val now = System.currentTimeMillis()
        val todo = ToDo(
            id = uiState.id ?: "",
            title = uiState.title,
            description = uiState.description,
            dateMillis = uiState.dateMillis,     // ← SALVA se escolhido
            timeMillis = uiState.timeMillis,     // ← SALVA se escolhido
            isCompleted = false,
            ownerId = ownerId,
            createdAt = now,
            updatedAt = now
        )
        viewModelScope.launch {
            toDoRepository.addTodo(todo)
        }
    }

}
