package com.example.lolchamps.feature.champions.presentation.mainScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.lolchamps.feature.champions.presentation.mainScreen.models.ChampionSummaryUiModel

@Composable
fun ChampionListItem(
    champion: ChampionSummaryUiModel,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier.padding(8.dp).clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        AsyncImage(
            model = champion.imageUrl,
            contentDescription = champion.name,
            modifier = Modifier.size(48.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = champion.name)
    }
}
