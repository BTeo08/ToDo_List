package com.example.todo_list.ui.feature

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
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todo_list.R
import com.example.todo_list.ui.theme.LightBlue
import com.example.todo_list.ui.theme.ToDo_ListTheme
import com.example.todo_list.ui.theme.White
import com.example.todo_list.ui.theme.WhiteBlue
import com.example.todo_list.ui.viewmodel.AuthUiState
import com.example.todo_list.ui.viewmodel.AuthViewModel
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun LoginScreen(
    onNavigateToSignUp: () -> Unit = {},
    onLoginSuccess: () -> Unit = {}
) {
    val vm: AuthViewModel = hiltViewModel()
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state) {
        if (state is AuthUiState.Authenticated) {
            onLoginSuccess()
        }
    }

    LoginContent(onLogin = { email, password -> vm.signIn(email, password) }, onNavigateToSignUp = onNavigateToSignUp, authState = state)
}

@Composable
fun LoginContent(onLogin: (String, String) -> Unit = { _, _ -> }, onNavigateToSignUp: () -> Unit = {}, authState: AuthUiState = AuthUiState.Unauthenticated) {
    Scaffold(modifier = Modifier.background(LightBlue)) { innerPadding ->
        Column(
            modifier = Modifier
                .consumeWindowInsets(innerPadding)
                .fillMaxSize()
                .background(WhiteBlue),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,

        ) {
            Box(contentAlignment = Alignment.TopCenter) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Lista de Tarefas",
                        color = White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                CardLogin(onLogin = onLogin, onNavigateToSignUp = onNavigateToSignUp, authState = authState)
            }

        }
    }
}

@Composable
fun CardLogin(onLogin: (String, String) -> Unit = { _, _ -> }, onNavigateToSignUp: () -> Unit = {}, authState: AuthUiState = AuthUiState.Unauthenticated) {
    val gradient = Brush.verticalGradient(listOf(LightBlue, WhiteBlue))
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var localError by remember { mutableStateOf("") }

    val isLoading = authState is AuthUiState.Loading
    val authErrorMsg = (authState as? AuthUiState.Error)?.message ?: ""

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
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    LoginHeaderImage()
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Login", fontSize = 24.sp, color = White, fontFamily = FontFamily.Default)
                }

                Row(modifier = Modifier.fillMaxWidth().padding(16.dp, 16.dp, 2.dp)) {
                    Text(text = "Usuário:", fontSize = 18.sp, color = White, fontFamily = FontFamily.Serif)
                }

                Row(modifier = Modifier.padding(16.dp, 2.dp)) {
                    TextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Digite seu e-mail", fontSize = 12.sp) }
                    )
                }

                Row(modifier = Modifier.fillMaxWidth().padding(16.dp, 2.dp)) {
                    Text(text = "Senha:", fontSize = 18.sp, color = White, fontFamily = FontFamily.Serif)
                }

                Row(modifier = Modifier.padding(16.dp, 2.dp)) {
                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("Digite sua senha", fontSize = 12.sp) },
                        visualTransformation = PasswordVisualTransformation()
                    )
                }

                if (localError.isNotEmpty()) {
                    Row(modifier = Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center) {
                        Text(text = localError, color = androidx.compose.ui.graphics.Color.Red)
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
                        if (email.isBlank() || password.isBlank()) {
                            localError = "Preencha todos os campos"
                        } else {
                            localError = ""
                            onLogin(email, password)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(150.dp, 16.dp, 16.dp).size(300.dp, 40.dp),
                    enabled = !isLoading
                ) {
                    Text(text = if (isLoading) "Entrando..." else "Entrar")
                }

                Row(modifier = Modifier.fillMaxWidth().padding(16.dp, 16.dp, 16.dp, 2.dp), horizontalArrangement = Arrangement.Center) {
                    Text(text = "Não tem conta?", color = White, fontSize = 16.sp)
                }

                androidx.compose.material3.TextButton(onClick = onNavigateToSignUp, modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Cadastre-se", fontSize = 18.sp, fontWeight = FontWeight.Medium, color = White)
                }
            }
        }
    }
}

@Composable
fun LoginHeaderImage() {
    Image(painter = painterResource(id = R.drawable.loginn), contentDescription = "Login", modifier = Modifier.size(140.dp))
}

@Preview
@Composable
private fun LoginContentPreview() {
    ToDo_ListTheme() {
        LoginContent()
    }
}