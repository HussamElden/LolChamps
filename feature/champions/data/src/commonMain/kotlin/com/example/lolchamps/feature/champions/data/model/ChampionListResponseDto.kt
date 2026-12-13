package com.example.lolchamps.feature.champions.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ChampionListResponseDto(
    val data: Map<String, ChampionSummaryDto>,
)
