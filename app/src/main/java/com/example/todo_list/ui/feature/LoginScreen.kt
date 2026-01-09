package com.example.todo_list.ui.feature

import android.R.attr.onClick
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.Icon
import androidx.compose.material.TextButton
import androidx.compose.material.TextField

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecureTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.R
import com.example.todo_list.ui.theme.Blue
import com.example.todo_list.ui.theme.LightBlue

import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    
}

@Composable
fun LoginContent() {
    Scaffold( modifier = Modifier.background(LightBlue)

    ) {innerPadding ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(innerPadding)
                .fillMaxSize()
                .background(WhiteBlue),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,

        ){
            Box(
                contentAlignment = Alignment.TopCenter){
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()

                ){
                    Text(
                        text = "Lista de Tarefas",
                        color = White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Box(modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,

                ) {
                cardLogin(
                )
            }


        }
    }
    
}

@Composable
fun cardLogin(modifier: Modifier = Modifier){
    val gradient = Brush.verticalGradient(
        listOf(
            LightBlue,
            WhiteBlue
        )
    )
    val user = rememberTextFieldState()
    val password = rememberTextFieldState()
    ElevatedCard(
        modifier = Modifier
            .size(300.dp, 550.dp)
            .fillMaxWidth(1f)



    ) {
        Box(
            modifier = Modifier
                .background(brush = gradient)
                .fillMaxWidth()
                .fillMaxSize()
                .padding(16.dp)

        ){ Column() {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ){
                LoginHeaderImage()
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Absolute.Center,

        ){
            Text(text = "Login",
                fontSize = 24.sp,
                color = White,
                fontFamily = FontFamily.Default)

        }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp, 16.dp, 2.dp)
            ){
                Text(
                    text = "Usuário:",
                    fontSize = 18.sp,
                    color = White,
                    fontFamily = FontFamily.Serif,

                )
            }
            Row(
                modifier = Modifier
                    .padding(16.dp, 2.dp)
            ){
                TextField(
                    state = user,
                    placeholder = {Text("Digite seu e-mail", fontSize =  12.sp)}
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp, 2.dp)
            ){
                Text(
                    text = "Senha:",
                    fontSize = 18.sp,
                    color = White,
                    fontFamily = FontFamily.Serif
                )
            }
            Row(
                modifier = Modifier
                    .padding(16.dp, 2.dp)
            ){
                SecureTextField(
                    state = password,
                    placeholder = {Text("Digite sua senha", fontSize =  12.sp)}
                )
            }
           FilledTonalButton(
               onClick = {},
               modifier = Modifier.fillMaxWidth()
                   .padding(150.dp,16.dp, 16.dp)
                   .size(300.dp,40.dp)
           ) {
               Text(
                   text = "Entrar"
               )
           }

            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(16.dp, 16.dp, 16.dp, 2.dp),
                horizontalArrangement = Arrangement.Center){
                Text(
                    text = "Não tem conta?",
                    color = White,
                    fontSize = 16.sp
                )
            }
            TextButton(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
                    ,

            ) {
                Text(
                    text = "Cadastre-se",
                    fontSize =  18.sp,
                    fontWeight = FontWeight.Medium,
                    color = White)
            }
        }
        }

    }
}

@Composable
fun LoginHeaderImage() {
    Image(
        painter = painterResource(id = R.drawable.loginn),
        contentDescription = "Login",
        modifier = Modifier.size(140.dp)
    )
}

@Preview
@Composable
private fun LoginContentPreview() {
    ToDo_ListTheme() {
        LoginContent()
    }
}