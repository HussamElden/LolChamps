package com.example.lolchamps.feature.champions.data.remote
import com.example.lolchamps.feature.champions.data.model.ChampionDetailsDto
import com.example.lolchamps.feature.champions.data.model.ChampionDetailsResponseDto
import com.example.lolchamps.feature.champions.data.model.ChampionListResponseDto
import com.example.lolchamps.feature.champions.data.model.ChampionSummaryDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class DataDragonRemoteDataSource(
    private val httpClient: HttpClient,
) {
    private var cachedVersion: String? = null

    private suspend fun getLatestVersion(): String {
        cachedVersion?.let { return it }

        val versions = httpClient.get(GET_LATEST_VERSION).body<List<String>>()

        return versions
            .firstOrNull()
            ?.also { cachedVersion = it }
            ?: error("Data Dragon returned no versions")
    }

    suspend fun getChampionList(): List<ChampionSummaryDto> {
        val version = getLatestVersion()
        return httpClient
            .get(GET_CHAMPION_LIST.replace("{version}", version))
            .body<ChampionListResponseDto>()
            .data.values
            .toList()
    }

    suspend fun getChampionDetails(id: String): ChampionDetailsDto {
        val version = getLatestVersion()
        val championDetailsResponse =
            httpClient
                .get(
                    GET_CHAMPION_DETAILS.replace("{version}", version).replace("{id}", id),
                ).body<ChampionDetailsResponseDto>()
        val championDetails =
            championDetailsResponse.data.values.find { it.id == id }
                ?: error("Champion '$id' was missing from the response")
        return championDetails.copy(version = version)
    }

    companion object {
        const val GET_LATEST_VERSION = "/api/versions.json"
        const val GET_CHAMPION_LIST = "/cdn/{version}/data/en_US/champion.json"

        const val GET_CHAMPION_DETAILS = "/cdn/{version}/data/en_US/champion/{id}.json"
    }
}
