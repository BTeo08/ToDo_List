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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue
import com.example.todo_list.ui.viewmodel.AuthUiState
import com.example.todo_list.ui.viewmodel.AuthViewModel
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun SignInScreen(
    onSignUpSuccess: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    val vm: AuthViewModel = hiltViewModel()
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state) {
        if (state is com.example.todo_list.ui.viewmodel.AuthUiState.Authenticated) {
            onSignUpSuccess()
        }
    }

    SignInContent(onSignUp = { email, password -> vm.signUp(email, password) }, onNavigateBack = onNavigateBack, authState = state)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignInContent(
    onSignUp: (String, String) -> Unit = { _, _ -> },
    onNavigateBack: () -> Unit = {},
    authState: AuthUiState = AuthUiState.Unauthenticated
) {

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
                IconButton(onClick = { onNavigateBack() }
                ) {
                    androidx.compose.material3.Icon(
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
                    androidx.compose.material3.Icon(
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
            CardSignUp(onSignUp = onSignUp, onNavigateBack = onNavigateBack, authState = authState)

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
fun CardSignUp(modifier: Modifier = Modifier, onSignUp: (String, String) -> Unit = { _, _ -> }, onNavigateBack: () -> Unit = {}, authState: AuthUiState = AuthUiState.Unauthenticated) {
    val gradient = Brush.verticalGradient(colors = listOf(LightBlue, WhiteBlue))
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf("") }

    val isLoading = authState is AuthUiState.Loading
    val authErrorMsg = (authState as? AuthUiState.Error)?.message ?: ""

    ElevatedCard(modifier = Modifier.fillMaxWidth(1F).padding(16.dp).size(300.dp, 500.dp)) {
        Box(modifier = Modifier.background(brush = gradient).fillMaxWidth().fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            Column(verticalArrangement = Arrangement.Center) {

                Row(modifier = Modifier.fillMaxWidth().padding(8.dp, 10.dp), horizontalArrangement = Arrangement.Center) {
                    TextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Insira um e-mail ", color = LightBlue) },
                        leadingIcon = { androidx.compose.material3.Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "usuário", tint = LightBlue) },
                        colors = TextFieldDefaults.colors(focusedContainerColor = White, unfocusedContainerColor = White)
                    )
                }

                Row(modifier = Modifier.fillMaxWidth().padding(8.dp, 10.dp), horizontalArrangement = Arrangement.Center) {
                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Insira uma senha forte", color = LightBlue) },
                        leadingIcon = { androidx.compose.material3.Icon(imageVector = Icons.Default.Lock, contentDescription = "senha", tint = LightBlue) },
                        colors = TextFieldDefaults.colors(focusedContainerColor = White, unfocusedContainerColor = White),
                        visualTransformation = PasswordVisualTransformation()
                    )
                }

                Row(modifier = Modifier.fillMaxWidth().padding(8.dp, 10.dp), horizontalArrangement = Arrangement.Center) {
                    TextField(
                        value = confirm,
                        onValueChange = { confirm = it },
                        placeholder = { Text("Confirme sua senha", color = LightBlue) },
                        leadingIcon = { androidx.compose.material3.Icon(imageVector = Icons.Default.Lock, contentDescription = "confirmar senha", tint = LightBlue) },
                        colors = TextFieldDefaults.colors(focusedContainerColor = White, unfocusedContainerColor = White),
                        visualTransformation = PasswordVisualTransformation()
                    )
                }

                if (showError.isNotEmpty()) {
                    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center) {
                        Text(text = showError, color = androidx.compose.ui.graphics.Color.Red)
                    }
                }

                if (authErrorMsg.isNotEmpty()) {
                    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center) {
                        Text(text = authErrorMsg, color = androidx.compose.ui.graphics.Color.Red)
                    }
                }

                FilledTonalButton(
                    onClick = {
                        if (isLoading) return@FilledTonalButton
                        if (password != confirm) {
                            showError = "As senhas não conferem"
                        } else if (email.isBlank() || password.isBlank()) {
                            showError = "Preencha todos os campos"
                        } else {
                            showError = ""
                            onSignUp(email, password)
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth().padding(16.dp).height(48.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(White)
                ) {
                    Text(text = if (isLoading) "Cadastrando..." else "Salvar", color = LightBlue, fontWeight = FontWeight.SemiBold)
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