package com.example.lolchamps.feature.champions.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object MainRoute

@Serializable
data class ChampionDetailsRoute(
    val championId: String,
)
