package com.example.triptracking.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController

@Composable
fun TripTrackingRoot() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Graph.AUTH
    ) {
        authGraph(navController)
    }
}

fun NavGraphBuilder.authGraph(navController: NavController){
    navigation(
        route = Graph.AUTH,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginRoot()
        }
    }
}


sealed class Screen(val route: String) {
    object Login: Screen("login")
}

object Graph {
    const val AUTH = "auth_graph"
    const val MAIN = "main_graph"
}