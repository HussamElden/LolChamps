package com.example.lolchamps.feature.champions.presentation.championDetails.models

data class ChampionDetailsUiModel(
    val name: String,
    val title: String,
    val splashImageUrl: String,
    val lore: String,
    val roles: List<String>,
    val stats: ChampionStatsUiModel,
    val passive: ChampionPassiveUiModel,
    val abilities: List<ChampionAbilityUiModel>,
)

data class ChampionStatsUiModel(
    val health: Double,
    val attackDamage: Double,
    val armor: Double,
    val magicResistance: Double,
    val attackSpeed: Double,
    val movementSpeed: Double,
)

data class ChampionPassiveUiModel(
    val name: String,
    val description: String,
    val imageUrl: String,
)

data class ChampionAbilityUiModel(
    val name: String,
    val description: String,
    val imageUrl: String,
)
