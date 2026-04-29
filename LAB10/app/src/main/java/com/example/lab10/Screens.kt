package com.example.lab10

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Color : Screen("color")
    object Typography : Screen("typography")
    object Layout : Screen("layout")
    object Components : Screen("components")
}
