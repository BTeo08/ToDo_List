package com.example.todo_list.ui.feature

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.domain.Teste
import com.example.todo_list.domain.ToDo
import com.example.todo_list.ui.theme.Blue
import com.example.todo_list.ui.theme.ToDo_ListTheme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.ui.input.pointer.motionEventSpy
import com.example.todo_list.domain.Teste2
import com.example.todo_list.ui.components.TodoItem
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue
import com.example.todo_list.ui.viewmodel.ToDoViewModel
import com.example.todo_list.ui.viewmodel.AuthViewModel
import androidx.hilt.navigation.compose.hiltViewModel


@Composable
fun ListScreen(
    onSignOut: () -> Unit = {},
    navigateToAddEditScreen: (id: Long?) -> Unit,
) {
    val authVm: AuthViewModel = hiltViewModel()
    val authState by authVm.uiState.collectAsState()
    val todoVm: ToDoViewModel = hiltViewModel()

    LaunchedEffect(authState) {
        if (authState is com.example.todo_list.ui.viewmodel.AuthUiState.Authenticated) {
            val uid = (authState as com.example.todo_list.ui.viewmodel.AuthUiState.Authenticated).session.uid
            todoVm.observeTodos(uid)
        }
    }

    val todos by todoVm.todos.collectAsState()

    ListContent(toDos = todos, onSignOut = {
        authVm.signOut()
        onSignOut()
    },
        onAddItenClick = navigateToAddEditScreen,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListContent(
    toDos: List<ToDo>,
    onSignOut: () -> Unit = {},
    onAddItenClick: (id: Long?) -> Unit,

) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = WhiteBlue,
                    titleContentColor = Color.White,
                ),

                title = {
                    Text(
                        text = "Minhas Tarefas",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif
                        )
                },
                navigationIcon = {
                    IconButton(onClick = {}
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar",
                            tint = Color.White,
                            modifier = Modifier.height(40.dp)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onSignOut
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Menu",
                            tint = Color.White,
                            modifier = Modifier.height(40.dp)
                        )
                    }
                }

            )

        },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {onAddItenClick(null)},
                        containerColor = WhiteBlue
                        )
                    {
                        Icon(Icons.Filled.Add,
                            "Adicionar Tarefa",
                            tint = White
                            )
                    }
                }
    ) {paddingValues ->
        LazyColumn(
            modifier = Modifier
                .consumeWindowInsets(paddingValues)
                .padding(10.dp, 70.dp,10.dp, 0.dp)
        ) {
            itemsIndexed(toDos) {index, toDo ->
                TodoItem(
                    Todo = toDo,
                    onCompletedChange = {},
                    onItemClick = {},
                    onDeleteClick = {},

                )
                if(index < toDos.lastIndex){
                    Spacer (modifier = Modifier.padding(8.dp))
                }
            }
        }


    }

}
@Preview
@Composable
private fun ListContentPreview() {
    ToDo_ListTheme() {
        ListContent(
            listOf(Teste, Teste2),
            onAddItenClick ={}
        )
    }
}