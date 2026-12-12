package com.example.lolchamps.feature.champions.data.repository

import com.example.lolchamps.feature.champions.data.mapper.toDomain
import com.example.lolchamps.feature.champions.data.remote.DataDragonRemoteDataSource
import com.example.lolchamps.feature.champions.domain.model.ChampionDetailsDomainModel
import com.example.lolchamps.feature.champions.domain.model.ChampionSummaryDomainModel
import com.example.lolchamps.feature.champions.domain.repository.ChampionRepository

class ChampionRepositoryImpl(private val dataSource: DataDragonRemoteDataSource):
    ChampionRepository {
    override suspend fun getChampions() = runCatching {
        dataSource.getChampionList().map { it.toDomain() }
    }

    override suspend fun getChampionDetails(id: String) = runCatching {
        dataSource.getChampionDetails(id).toDomain()
    }
}