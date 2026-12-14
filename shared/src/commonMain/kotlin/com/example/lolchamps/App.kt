package com.example.lolchamps

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.tooling.preview.Preview
import com.example.lolchamps.feature.champions.data.di.championDataModule
import com.example.lolchamps.feature.champions.presentation.di.championPresentationModule
import com.example.lolchamps.feature.champions.presentation.mainScreen.MainScreen
import org.koin.compose.KoinApplication
import org.koin.dsl.koinConfiguration

@Composable
@Preview
fun App() {
    LaunchedEffect(Unit) { initCoil() }
    KoinApplication(
        configuration =
            koinConfiguration(declaration = {
                modules(
                    championPresentationModule,
                    championDataModule,
                )
            }),
        content = {
            MaterialTheme {
                MainScreen()
            }
        },
    )
}
