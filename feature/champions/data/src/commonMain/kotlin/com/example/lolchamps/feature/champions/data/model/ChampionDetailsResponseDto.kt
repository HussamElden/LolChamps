package com.example.lolchamps.feature.champions.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ChampionDetailsResponseDto(
    val data: Map<String, ChampionDetailsDto>,
)
