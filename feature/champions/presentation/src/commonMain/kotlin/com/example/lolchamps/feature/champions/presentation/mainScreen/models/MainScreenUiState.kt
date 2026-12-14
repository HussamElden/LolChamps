package com.example.lolchamps.feature.champions.presentation.mainScreen.models

data class MainScreenUiState(
    val championList: List<ChampionSummaryUiModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
)
