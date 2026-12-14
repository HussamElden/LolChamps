package com.example.lolchamps.feature.champions.presentation.championDetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionDetailsUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionStatsUiModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ChampionDetailsScreen(championId: String) {
    val viewmodel: ChampionDetailsViewmodel = koinViewModel()
    val state by viewmodel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(championId) {
        viewmodel.getChampionDetails(championId)
    }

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
            state.championDetails?.let { details ->
                ChampionDetailsContent(details = details)
            }
        }
    }
}

@Composable
private fun ChampionDetailsContent(details: ChampionDetailsUiModel) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item {
            AsyncImage(
                model = details.splashImageUrl,
                contentDescription = details.name,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Crop,
            )
        }
        item {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = details.name, style = MaterialTheme.typography.headlineMedium)
                Text(text = details.title, style = MaterialTheme.typography.titleMedium)
                Text(text = details.roles.joinToString(", "))
            }
        }
        item {
            Text(
                text = details.lore,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }
        item {
            ChampionStatsSection(stats = details.stats)
        }
        item {
            ChampionAbilityRow(
                name = details.passive.name,
                description = details.passive.description,
                imageUrl = details.passive.imageUrl,
            )
        }
        items(details.abilities) { ability ->
            ChampionAbilityRow(
                name = ability.name,
                description = ability.description,
                imageUrl = ability.imageUrl,
            )
        }
    }
}

@Composable
private fun ChampionStatsSection(stats: ChampionStatsUiModel) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Health: ${stats.health}")
        Text(text = "Attack Damage: ${stats.attackDamage}")
        Text(text = "Armor: ${stats.armor}")
        Text(text = "Magic Resistance: ${stats.magicResistance}")
        Text(text = "Attack Speed: ${stats.attackSpeed}")
        Text(text = "Movement Speed: ${stats.movementSpeed}")
    }
}

@Composable
private fun ChampionAbilityRow(
    name: String,
    description: String,
    imageUrl: String,
) {
    Row(modifier = Modifier.padding(8.dp)) {
        AsyncImage(
            model = imageUrl,
            contentDescription = name,
            modifier = Modifier.size(48.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = name, style = MaterialTheme.typography.titleSmall)
            Text(text = description, style = MaterialTheme.typography.bodySmall)
        }
    }
}
