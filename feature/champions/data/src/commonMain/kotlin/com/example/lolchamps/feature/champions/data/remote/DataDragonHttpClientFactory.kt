package com.example.lolchamps.feature.champions.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

internal const val DATA_DRAGON_HOST =
    "ddragon.leagueoflegends.com"

internal object DataDragonHttpClientFactory {
    fun create(): HttpClient =
        HttpClient {
            expectSuccess = true

            defaultRequest {
                url {
                    protocol = URLProtocol.HTTPS
                    host = DATA_DRAGON_HOST
                }
            }

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    },
                )
            }
        }
}
