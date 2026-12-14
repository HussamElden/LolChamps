package com.example.lolchamps.feature.champions.presentation.mainScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun MainScreen(onChampionClick: (championId: String) -> Unit) {
    val viewmodel: MainScreenViewmodel = koinViewModel()
    val state by
        viewmodel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) {
        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
        } else if (state.error != null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = state.error ?: "")
            }
        } else {
            LazyColumn {
                state.championList.let { list ->
                    items(list.size) { index ->
                        val champion = list[index]
                        ChampionListItem(
                            champion = champion,
                            onClick = { onChampionClick(champion.id) },
                        )
                    }
                }
            }
        }
    }
}
