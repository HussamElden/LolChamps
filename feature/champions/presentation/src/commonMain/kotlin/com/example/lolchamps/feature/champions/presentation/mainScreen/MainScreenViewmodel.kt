package com.example.lolchamps.feature.champions.presentation.mainScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lolchamps.feature.champions.domain.usecase.GetChampionListUseCase
import com.example.lolchamps.feature.champions.domain.usecase.SearchChampionListUseCase
import com.example.lolchamps.feature.champions.presentation.mainScreen.mapper.toUiModel
import com.example.lolchamps.feature.champions.presentation.mainScreen.models.MainScreenUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainScreenViewmodel(
    private val getChampionListUseCase: GetChampionListUseCase,
    private val searchChampionListUseCase: SearchChampionListUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(MainScreenUiState())
    val uiState: StateFlow<MainScreenUiState> = _uiState.asStateFlow()

    init {
        getChampionList()
    }

    fun getChampionList() =
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            getChampionListUseCase()
                .onSuccess { champions ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            championList = champions.map { champion -> champion.toUiModel() },
                        )
                    }
                }.onFailure { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.message ?: "Something went wrong",
                        )
                    }
                }
        }

    fun searchChampionList(query: String) =
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

//        searchChampionListUseCase(championList = _uiState.value.championList,query)
//            .onSuccess { champions ->
//                _uiState.update {
//                    it.copy(isLoading = false,
//                        championList = champions.map { champion -> champion.toUiModel() })
//                }
//            }
//            .onFailure { throwable ->
//                _uiState.update { it.copy(isLoading = false,
//                    error = throwable.message ?: "Something went wrong") }
//            }
        }
}
