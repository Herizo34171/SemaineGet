package com.get.semaine.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object EventDetail : Screen("event_detail/{eventId}") {
        fun createRoute(id: Int) = "event_detail/$id"
    }
    object Login : Screen("login")
}