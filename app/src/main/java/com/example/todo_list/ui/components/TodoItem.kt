package com.example.todo_list.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.Card
import androidx.compose.material.Checkbox
import androidx.compose.material.CheckboxColors
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.domain.Teste
import com.example.todo_list.domain.Teste2
import com.example.todo_list.domain.ToDo
import com.example.todo_list.ui.theme.Blue
import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.RegularBlue
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue

@Composable
fun TodoItem(
    Todo: ToDo,
    //CRIAR UM FLUXO DAS AÇÕES DO ITEM
    //ao mudar a checkBox
    onCompletedChange: (Boolean) -> Unit,
    //Ao clicar no item como um todo
    onItemClick: () -> Unit,
    //clicar no botão de deletar
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier) {
    Surface(
        onClick = onItemClick,
    modifier = Modifier,
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(
            width= 1.dp,
            color = RegularBlue,
        )
    ){ Row(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,

    ) {
        Checkbox(
            checked = Todo.isCompleted,
            onCheckedChange = onCompletedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = LightBlue,              // cor da caixinha marcada
                uncheckedColor = Color.Gray,                   // borda quando desmarcada
                checkmarkColor = Color.White,                  // cor do ✔
                disabledColor = Color.LightGray)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column(
            modifier = Modifier.weight(1F)
        ) {
            Text(
                text = Todo.title,
                style = MaterialTheme.typography.h5,
                color = RegularBlue
            )
            Todo.description?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = Todo.description,
                style = MaterialTheme.typography.subtitle1,
                color = RegularBlue
            )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        IconButton(
            onClick = onDeleteClick,
        ){
            Icon(imageVector = Icons.Filled.Delete, contentDescription = "Delete",
                tint = LightBlue)
        }
    }
    }
}



@Preview
@Composable
private fun TodoItemPreview() {
    ToDo_ListTheme(){
        TodoItem(
            Todo=Teste,
            onCompletedChange={},
            onItemClick={},
            onDeleteClick={},
        )
    }
    
}
@Preview
@Composable
private fun TodoItemPreview2() {
    ToDo_ListTheme(){
        TodoItem(
            Todo = Teste2,
            onCompletedChange={},
            onItemClick={},
            onDeleteClick={},
        )
    }

}