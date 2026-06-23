package com.logcat.realtimechatapp.navigation

sealed class Screen(val route: String) {

    object Login : Screen("login")

    object Register : Screen("register")

    object Home : Screen("home")

    object Chat : Screen("chat/{uid}/{name}") {

        fun createRoute(
            uid: String,
            name: String
        ): String {

            return "chat/$uid/$name"
        }
    }
}