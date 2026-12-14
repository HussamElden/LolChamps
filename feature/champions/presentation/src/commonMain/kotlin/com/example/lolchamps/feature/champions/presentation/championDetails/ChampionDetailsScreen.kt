package com.example.lolchamps.feature.champions.presentation.championDetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionDetailsUiModel
import com.example.lolchamps.feature.champions.presentation.championDetails.models.ChampionStatsUiModel
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.round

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
                Text(
                    text = details.name,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "${details.title} · ${details.roles.joinToString(", ")}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        item { SectionHeader(title = "Lore") }
        item {
            Text(
                text = details.lore,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        item { SectionHeader(title = "Stats") }
        item { ChampionStatsSection(stats = details.stats) }
        item { SectionHeader(title = "Abilities") }
        item {
            ChampionAbilityCard(
                name = details.passive.name,
                description = details.passive.description,
                imageUrl = details.passive.imageUrl,
                tag = "Passive",
            )
        }
        items(details.abilities) { ability ->
            ChampionAbilityCard(
                name = ability.name,
                description = ability.description,
                imageUrl = ability.imageUrl,
            )
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

@Composable
private fun ChampionStatsSection(stats: ChampionStatsUiModel) {
    ElevatedCard(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            StatRow(label = "Health", value = stats.health.toWholeNumberString())
            StatRow(label = "Attack Damage", value = stats.attackDamage.toWholeNumberString())
            StatRow(label = "Armor", value = stats.armor.toWholeNumberString())
            StatRow(label = "Magic Resistance", value = stats.magicResistance.toWholeNumberString())
            StatRow(label = "Attack Speed", value = stats.attackSpeed.toTwoDecimalString())
            StatRow(label = "Movement Speed", value = stats.movementSpeed.toWholeNumberString())
        }
    }
}

@Composable
private fun StatRow(
    label: String,
    value: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

private fun Double.toWholeNumberString(): String = round(this).toInt().toString()

private fun Double.toTwoDecimalString(): String = (round(this * 100) / 100).toString()

@Composable
private fun ChampionAbilityCard(
    name: String,
    description: String,
    imageUrl: String,
    tag: String? = null,
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            AsyncImage(
                model = imageUrl,
                contentDescription = name,
                modifier = Modifier.size(56.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                if (tag != null) {
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}
