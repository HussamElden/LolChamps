package com.example.lolchamps.feature.champions.data.mapper

import com.example.lolchamps.feature.champions.data.model.ChampionDetailsDto
import com.example.lolchamps.feature.champions.data.model.ChampionInfoDto
import com.example.lolchamps.feature.champions.data.model.ChampionPassiveDto
import com.example.lolchamps.feature.champions.data.model.ChampionSpellDto
import com.example.lolchamps.feature.champions.data.model.ChampionSpellLevelTipDto
import com.example.lolchamps.feature.champions.data.model.ChampionSpellVarDto
import com.example.lolchamps.feature.champions.data.model.ChampionStatsDto
import com.example.lolchamps.feature.champions.data.model.ChampionSummaryDto
import com.example.lolchamps.feature.champions.data.model.SkinDto
import com.example.lolchamps.feature.champions.data.remote.DATA_DRAGON_HOST
import com.example.lolchamps.feature.champions.domain.model.ChampionDetailsDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionInfoDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionPassiveDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSpellDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSpellLevelTipDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSpellVarDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionStatsDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSummaryDomainModel
import com.example.lolchamps.feature.champions.domain.model.SkinDomainModel
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.longOrNull

internal fun ChampionSummaryDto.toDomain(): ChampionSummaryDomainModel =
    ChampionSummaryDomainModel(
        version = version,
        id = id,
        key = key,
        name = name,
        title = title,
        summary = blurb,
        gameplayRatings = info.toDomain(),
        imageUrl = buildChampionImageUrl(version = version, fileName = image.full),
        roles = tags,
        resourceType = partype,
        stats = stats.toDomain(),
    )

private fun buildChampionImageUrl(
    version: String,
    fileName: String,
): String = "https://$DATA_DRAGON_HOST/cdn/$version/img/champion/$fileName"

private fun buildChampionSplashUrl(id: String): String = "https://$DATA_DRAGON_HOST/cdn/img/champion/splash/${id}_0.jpg"

private fun buildSpellImageUrl(
    version: String,
    fileName: String,
): String = "https://$DATA_DRAGON_HOST/cdn/$version/img/spell/$fileName"

private fun buildPassiveImageUrl(
    version: String,
    fileName: String,
): String = "https://$DATA_DRAGON_HOST/cdn/$version/img/passive/$fileName"

internal fun ChampionDetailsDto.toDomain(): ChampionDetailsDomainModel =
    ChampionDetailsDomainModel(
        id = id,
        key = key,
        name = name,
        title = title,
        splashImageUrl = buildChampionSplashUrl(id),
        skins = skins.map(SkinDto::toDomain),
        lore = lore,
        allyTips = allytips,
        enemyTips = enemytips,
        roles = tags,
        resourceType = partype,
        stats = stats.toDomain(),
        abilities = spells.map { it.toDomain(version = version) },
        passive = passive.toDomain(version = version),
    )

private fun ChampionInfoDto.toDomain(): ChampionInfoDomainModel =
    ChampionInfoDomainModel(
        attackRating = attack,
        defenseRating = defense,
        magicRating = magic,
        difficultyRating = difficulty,
    )

private fun ChampionStatsDto.toDomain(): ChampionStatsDomainModel =
    ChampionStatsDomainModel(
        health = hp,
        healthPerLevel = hpperlevel,
        resource = mp,
        resourcePerLevel = mpperlevel,
        movementSpeed = movespeed,
        armor = armor,
        armorPerLevel = armorperlevel,
        magicResistance = spellblock,
        magicResistancePerLevel = spellblockperlevel,
        attackRange = attackrange,
        healthRegeneration = hpregen,
        healthRegenerationPerLevel = hpregenperlevel,
        resourceRegeneration = mpregen,
        resourceRegenerationPerLevel = mpregenperlevel,
        criticalStrikeChance = crit,
        criticalStrikeChancePerLevel = critperlevel,
        attackDamage = attackdamage,
        attackDamagePerLevel = attackdamageperlevel,
        attackSpeedPerLevel = attackspeedperlevel,
        attackSpeed = attackspeed,
    )

private fun SkinDto.toDomain(): SkinDomainModel =
    SkinDomainModel(
        id = id,
        skinNumber = num,
        name = name,
        hasChromas = chromas,
    )

private fun ChampionSpellDto.toDomain(version: String): ChampionSpellDomainModel =
    ChampionSpellDomainModel(
        id = id,
        name = name,
        description = description,
        tooltip = tooltip,
        levelScaling = leveltip.toDomain(),
        maxRank = maxrank,
        cooldown = cooldown,
        cooldownDisplay = cooldownBurn,
        cost = cost,
        costDisplay = costBurn,
        dataValues = datavalues.toDomainMap(),
        effect = effect,
        effectDisplayValues = effectBurn,
        variables = vars.map(ChampionSpellVarDto::toDomain),
        costType = costType,
        maxAmmo = maxammo,
        range = range,
        rangeDisplay = rangeBurn,
        imageUrl = buildSpellImageUrl(version = version, fileName = image.full),
        resource = resource,
    )

private fun ChampionSpellLevelTipDto.toDomain(): ChampionSpellLevelTipDomainModel =
    ChampionSpellLevelTipDomainModel(
        label = label,
        effect = effect,
    )

private fun ChampionSpellVarDto.toDomain(): ChampionSpellVarDomainModel =
    ChampionSpellVarDomainModel(
        link = link,
        coefficients = coeff,
        key = key,
    )

private fun ChampionPassiveDto.toDomain(version: String): ChampionPassiveDomainModel =
    ChampionPassiveDomainModel(
        name = name,
        description = description,
        imageUrl = buildPassiveImageUrl(version = version, fileName = image.full),
    )

private fun JsonObject.toDomainMap(): Map<String, Any> =
    entries
        .mapNotNull { (key, value) ->
            value.toDomainValue()?.let { key to it }
        }.toMap()

private fun JsonElement.toDomainValue(): Any? =
    when (this) {
        JsonNull -> null
        is JsonObject ->
            entries
                .mapNotNull { (key, value) ->
                    value.toDomainValue()?.let { key to it }
                }.toMap()
        is JsonArray -> map(JsonElement::toDomainValue)
        is JsonPrimitive ->
            when {
                isString -> content
                booleanOrNull != null -> booleanOrNull
                longOrNull != null -> longOrNull
                doubleOrNull != null -> doubleOrNull
                else -> content
            }
    }
