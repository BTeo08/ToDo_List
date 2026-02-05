package com.example.todo_list.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.todo_list.ui.feature.AddEditScreen
import com.example.todo_list.ui.feature.LoginScreen
import com.example.todo_list.ui.feature.SignInScreen
import com.example.todo_list.ui.feature.ListScreen
import com.example.todo_list.ui.viewmodel.AuthViewModel
import com.example.todo_list.ui.viewmodel.AuthUiState
import kotlinx.serialization.Serializable

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val LIST = "list"
}

@Composable
fun ToDoNavHost() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.uiState.collectAsState()

    // react to auth state changes to navigate
    LaunchedEffect(authState) {
        when (authState) {
            is AuthUiState.Authenticated -> {
                // go to list when authenticated
                navController.navigate(Routes.LIST) {
                    popUpTo(Routes.LOGIN) { inclusive = true }
                }
            }
            is AuthUiState.Unauthenticated -> {
                // go to login when unauthenticated
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.LIST) { inclusive = true }
                }
            }
            else -> {
                // Loading or Error: keep current screen
            }
        }
    }

    val start = if (authState is AuthUiState.Authenticated) Routes.LIST else Routes.LOGIN
    @Serializable
    data class AddEditRoute(val id: Long? = null)


    NavHost(navController = navController, startDestination = start) {
        composable(Routes.LOGIN) {
            LoginScreen(onNavigateToSignUp = { navController.navigate(Routes.SIGNUP) })
        }
        composable(Routes.SIGNUP) {
            SignInScreen(onSignUpSuccess = { navController.navigate(Routes.LIST) {
                popUpTo(Routes.SIGNUP) { inclusive = true }
            } }, onNavigateBack = { navController.popBackStack() })
        }
        composable(Routes.LIST) {
            ListScreen(onSignOut = {
                navController.navigate(Routes.LOGIN) {
                    popUpTo(Routes.LIST) { inclusive = true }
                }
            },
                navigateToAddEditScreen = {id ->
                    navController.navigate(AddEditRoute(id = id))

                }
            )
        }
        composable<AddEditRoute>{backStackEntry ->
            val adddEditRoute = backStackEntry.toRoute<AddEditRoute>()
            AddEditScreen()
        }

    }
}