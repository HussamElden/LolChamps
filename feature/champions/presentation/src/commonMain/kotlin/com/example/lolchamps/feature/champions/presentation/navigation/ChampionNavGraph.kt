package com.example.lolchamps.feature.champions.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.lolchamps.feature.champions.presentation.championDetails.ChampionDetailsScreen
import com.example.lolchamps.feature.champions.presentation.mainScreen.MainScreen

fun NavGraphBuilder.championNavGraph(navController: NavController) {
    composable<MainRoute> {
        MainScreen(
            onChampionClick = { championId ->
                navController.navigate(ChampionDetailsRoute(championId))
            },
        )
    }
    composable<ChampionDetailsRoute> { backStackEntry ->
        val route = backStackEntry.toRoute<ChampionDetailsRoute>()
        ChampionDetailsScreen(championId = route.championId)
    }
}
