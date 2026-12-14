package com.example.lolchamps.feature.champions.presentation.mainScreen.mapper

import com.example.lolchamps.feature.champions.domain.model.ChampionSummaryDomainModel
import com.example.lolchamps.feature.champions.presentation.mainScreen.models.ChampionSummaryUiModel

fun ChampionSummaryDomainModel.toUiModel(): ChampionSummaryUiModel =
    ChampionSummaryUiModel(
        id = id,
        name = name,
        imageUrl = imageUrl,
        roles = roles,
    )
