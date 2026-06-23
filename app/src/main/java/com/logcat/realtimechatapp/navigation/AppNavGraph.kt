package com.logcat.realtimechatapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.logcat.realtimechatapp.data.model.User
import com.logcat.realtimechatapp.ui.screen.ChatScreen
import com.logcat.realtimechatapp.ui.screen.HomeScreen
import com.logcat.realtimechatapp.ui.screen.LoginScreen
import com.logcat.realtimechatapp.ui.screen.RegisterScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Login.route) {

            LoginScreen(
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                },
                onLoginSuccess = {

                    navController.navigate(
                        Screen.Home.route
                    ) {
                        popUpTo(Screen.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(Screen.Register.route) {

            RegisterScreen(
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Home.route) {

            HomeScreen(
                onUserClick = { user: User ->

                    navController.navigate(
                        Screen.Chat.createRoute(
                            user.uid,
                            user.name
                        )
                    )
                }
            )
        }

        composable(
            route = Screen.Chat.route
        ) { backStackEntry ->

            val uid =
                backStackEntry.arguments
                    ?.getString("uid")
                    ?: ""

            val name =
                backStackEntry.arguments
                    ?.getString("name")
                    ?: ""

            ChatScreen(
                userUid = uid,
                userName = name
            )
        }
    }
}