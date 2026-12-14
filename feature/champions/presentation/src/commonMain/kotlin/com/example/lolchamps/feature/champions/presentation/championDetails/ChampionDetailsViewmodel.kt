package com.example.lolchamps.feature.champions.presentation.championDetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lolchamps.feature.champions.domain.usecase.GetChampionDetailsUseCase
import com.example.lolchamps.feature.champions.presentation.championDetails.mapper.toUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionDetailsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChampionDetailsViewmodel(
    private val getChampionDetailsUseCase: GetChampionDetailsUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(ChampionDetailsUiState())
    val uiState: StateFlow<ChampionDetailsUiState> = _uiState.asStateFlow()

    fun getChampionDetails(id: String) =
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            getChampionDetailsUseCase(id)
                .onSuccess { championDetails ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            championDetails = championDetails.toUiModel(),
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
}
