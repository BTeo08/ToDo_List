package com.example.todo_list.Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todo_list.ui.feature.LoginScreen
import kotlinx.serialization.Serializable

@Serializable
object loginRoute

@Composable
fun ToDoNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, loginRoute) {
        composable<loginRoute>{
            LoginScreen()
        }
    }
}