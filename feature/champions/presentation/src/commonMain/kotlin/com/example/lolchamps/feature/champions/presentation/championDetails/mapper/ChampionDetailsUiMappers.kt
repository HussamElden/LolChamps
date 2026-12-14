package com.example.lolchamps.feature.champions.presentation.championDetails.mapper

import com.example.lolchamps.feature.champions.domain.model.ChampionDetailsDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionPassiveDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSpellDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionStatsDomainModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionAbilityUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionDetailsUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionPassiveUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionStatsUiModel

fun ChampionDetailsDomainModel.toUiModel(): ChampionDetailsUiModel =
    ChampionDetailsUiModel(
        name = name,
        title = title,
        splashImageUrl = splashImageUrl,
        lore = lore,
        roles = roles,
        stats = stats.toUiModel(),
        passive = passive.toUiModel(),
        abilities = abilities.map { it.toUiModel() },
    )

private fun ChampionStatsDomainModel.toUiModel(): ChampionStatsUiModel =
    ChampionStatsUiModel(
        health = health,
        attackDamage = attackDamage,
        armor = armor,
        magicResistance = magicResistance,
        attackSpeed = attackSpeed,
        movementSpeed = movementSpeed,
    )

private fun ChampionPassiveDomainModel.toUiModel(): ChampionPassiveUiModel =
    ChampionPassiveUiModel(
        name = name,
        description = description,
        imageUrl = imageUrl,
    )

private fun ChampionSpellDomainModel.toUiModel(): ChampionAbilityUiModel =
    ChampionAbilityUiModel(
        name = name,
        description = description,
        imageUrl = imageUrl,
    )
