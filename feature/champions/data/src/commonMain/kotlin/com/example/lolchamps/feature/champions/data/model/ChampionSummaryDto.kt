package com.example.lolchamps.feature.champions.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ChampionSummaryDto(
    val version: String,
    val id: String,
    val key: String,
    val name: String,
    val title: String,
    val blurb: String,
    val info: ChampionInfoDto,
    val image: ImageDto,
    val tags: List<String>,
    val partype: String,
    val stats: ChampionStatsDto,
)

@Serializable
data class ChampionInfoDto(
    val attack: Int,
    val defense: Int,
    val magic: Int,
    val difficulty: Int,
)

@Serializable
data class ImageDto(
    val full: String,
    val sprite: String,
    val group: String,
    val x: Int,
    val y: Int,
    val w: Int,
    val h: Int,
)

@Serializable
data class ChampionStatsDto(
    val hp: Double,
    val hpperlevel: Double,
    val mp: Double,
    val mpperlevel: Double,
    val movespeed: Double,
    val armor: Double,
    val armorperlevel: Double,
    val spellblock: Double,
    val spellblockperlevel: Double,
    val attackrange: Double,
    val hpregen: Double,
    val hpregenperlevel: Double,
    val mpregen: Double,
    val mpregenperlevel: Double,
    val crit: Double,
    val critperlevel: Double,
    val attackdamage: Double,
    val attackdamageperlevel: Double,
    val attackspeedperlevel: Double,
    val attackspeed: Double,
)
