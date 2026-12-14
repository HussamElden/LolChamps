package com.example.lolchamps.feature.champions.presentation.championDetails.models

data class ChampionDetailsUiState(
    val championDetails: ChampionDetailsUiModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
)
