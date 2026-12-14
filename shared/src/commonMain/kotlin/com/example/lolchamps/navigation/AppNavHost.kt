package com.example.lolchamps.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.lolchamps.feature.champions.presentation.navigation.MainRoute
import com.example.lolchamps.feature.champions.presentation.navigation.championNavGraph

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = MainRoute) {
        championNavGraph(navController)
    }
}
