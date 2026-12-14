package com.example.lolchamps.feature.champions.presentation.di

import com.example.lolchamps.feature.champions.domain.usecase.GetChampionDetailsUseCase
import com.example.lolchamps.feature.champions.domain.usecase.GetChampionListUseCase
import com.example.lolchamps.feature.champions.domain.usecase.SearchChampionListUseCase
import com.example.lolchamps.feature.champions.presentation.championDetails.ChampionDetailsViewmodel
import com.example.lolchamps.feature.champions.presentation.mainScreen.MainScreenViewmodel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val championPresentationModule =
    module {
        factory { GetChampionListUseCase(get()) }
        factory { SearchChampionListUseCase() }
        factory { GetChampionDetailsUseCase(get()) }

        viewModelOf(::MainScreenViewmodel)
        viewModelOf(::ChampionDetailsViewmodel)
    }
