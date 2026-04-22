package com.sit305.myapplication3.navigation

sealed class AppRoute(val route: String) {
    data object Login : AppRoute("login")
    data object Register : AppRoute("register")
    data object Interests : AppRoute("interests")
    data object Home : AppRoute("home")
    data object Quiz : AppRoute("quiz")
    data object Results : AppRoute("results")
}
