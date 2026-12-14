package com.example.lolchamps.feature.champions.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class ChampionDetailsDto(
    val version: String = "",
    val id: String,
    val key: String,
    val name: String,
    val title: String,
    val image: ImageDto,
    val skins: List<SkinDto>,
    val lore: String,
    val allytips: List<String>,
    val enemytips: List<String>,
    val tags: List<String>,
    val partype: String,
    val stats: ChampionStatsDto,
    val spells: List<ChampionSpellDto>,
    val passive: ChampionPassiveDto,
)

@Serializable
data class SkinDto(
    val id: String,
    val num: Int,
    val name: String,
    val chromas: Boolean,
)

@Serializable
data class ChampionSpellDto(
    val id: String,
    val name: String,
    val description: String,
    val tooltip: String,
    val leveltip: ChampionSpellLevelTipDto,
    val maxrank: Int,
    val cooldown: List<Double>,
    val cooldownBurn: String,
    val cost: List<Int>,
    val costBurn: String,
    val datavalues: JsonObject,
    val effect: List<List<Double>?>,
    val effectBurn: List<String?>,
    val vars: List<ChampionSpellVarDto>,
    val costType: String,
    val maxammo: String,
    val range: List<Int>,
    val rangeBurn: String,
    val image: ImageDto,
    val resource: String,
)

@Serializable
data class ChampionSpellLevelTipDto(
    val label: List<String>,
    val effect: List<String>,
)

@Serializable
data class ChampionSpellVarDto(
    val link: String,
    val coeff: List<Double>,
    val key: String,
)

@Serializable
data class ChampionPassiveDto(
    val name: String,
    val description: String,
    val image: ImageDto,
)
