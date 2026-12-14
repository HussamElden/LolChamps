package com.example.lolchamps.feature.champions.data.di

import com.example.lolchamps.feature.champions.data.remote.DataDragonHttpClientFactory
import com.example.lolchamps.feature.champions.data.remote.DataDragonRemoteDataSource
import com.example.lolchamps.feature.champions.data.repository.ChampionRepositoryImpl
import com.example.lolchamps.feature.champions.domain.repository.ChampionRepository
import org.koin.dsl.module

val championDataModule =
    module {
        single { DataDragonHttpClientFactory.create() }
        single { DataDragonRemoteDataSource(get()) }
        single<ChampionRepository> { ChampionRepositoryImpl(get()) }
    }
