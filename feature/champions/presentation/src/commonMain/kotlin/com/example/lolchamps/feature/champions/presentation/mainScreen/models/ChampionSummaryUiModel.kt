package com.example.lolchamps.feature.champions.presentation.mainScreen.models

data class ChampionSummaryUiModel(
    val id: String,
    val name: String,
    val imageUrl: String,
    val roles: List<String>,
)
