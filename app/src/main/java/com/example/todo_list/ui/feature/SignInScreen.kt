package com.example.todo_list.ui.feature

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.Icon
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton

import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecureTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue

@Composable
fun SignInScreen(modifier: Modifier = Modifier) {
    SignInContent()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInContent() {

    val sucsses = {}

    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = WhiteBlue,
                titleContentColor = Color.White,
            ),

            title = {
                Text(
                    text = "Cadastrar novo usuário",
                    fontSize = 24.sp,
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
                IconButton(onClick = {}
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

        )
    { innerPadding ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(innerPadding)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        )
        {
            Row(){
                Text(
                    text = "Insira os dados abaixo para cadastrar novo usuário"
                )
            }
            CardCadastro()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ){
                Text(
                    text = " 'Sucesso ou não'",
                )
            }
        }

    }
}

@Composable
fun CardCadastro(modifier: Modifier = Modifier) {
    var gradient = Brush.verticalGradient(
        colors = listOf(
            LightBlue,
            WhiteBlue
        )

    )
    val user = rememberTextFieldState()
    val senha = rememberTextFieldState()
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth(1F)
            .padding(16.dp)
            .size(300.dp, 500.dp),

    ) {
        Box(
            modifier = Modifier
                .background(brush = gradient)
                .fillMaxWidth()
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ){
            Column(
                verticalArrangement = Arrangement.Center
            ){

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp, 10.dp),
                    horizontalArrangement = Arrangement.Center
                ){
                    TextField(
                        state = user,
                        placeholder = {
                            Text("Insira um e-mail ",
                                color = LightBlue)},
                        leadingIcon =
                            {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    contentDescription = "usuário",
                                    tint = LightBlue)
                            },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = White,
                            unfocusedContainerColor = White,

                        )

                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp, 10.dp),
                    horizontalArrangement = Arrangement.Center
                ){
                    SecureTextField(
                        state = senha,
                        placeholder = {
                            Text("Insira uma senha forte",
                                color = LightBlue)},
                        leadingIcon =
                            {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "senha",
                                    tint = LightBlue)
                            },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = White,
                            unfocusedContainerColor = White,

                            )

                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp, 10.dp),
                    horizontalArrangement = Arrangement.Center
                ){
                    SecureTextField(
                        
                        state = senha,
                        placeholder = {
                            Text("Confirme sua senha",
                                color = LightBlue)},
                        leadingIcon =
                            {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "confirmar senha",
                                    tint = LightBlue)
                            },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = White,
                            unfocusedContainerColor = White,

                            )

                    )
                }

                FilledTonalButton (
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(200.dp, 16.dp, 26.dp)
                        .size(80.dp, 50.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(White)

                ) {
                    Text(
                        text = "Salvar",
                        color = LightBlue,
                        fontWeight = FontWeight.SemiBold
                    )
                }

            }
        }
    }
    
}



@Preview
@Composable
private fun SignInPreview() {
    ToDo_ListTheme() {
        SignInContent()
    }
}