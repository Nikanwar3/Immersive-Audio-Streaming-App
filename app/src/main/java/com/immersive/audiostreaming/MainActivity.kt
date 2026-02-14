package com.immersive.audiostreaming

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.immersive.audiostreaming.presentation.equalizer.EqualizerScreen
import com.immersive.audiostreaming.presentation.player.PlayerScreen
import com.immersive.audiostreaming.presentation.theme.ImmersiveAudioStreamingTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity for the audio streaming app.
 * Uses Jetpack Compose for UI and Navigation Compose for screen navigation.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            ImmersiveAudioStreamingTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AudioStreamingApp()
                }
            }
        }
    }
}

@Composable
fun AudioStreamingApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = "player"
    ) {
        composable("player") {
            PlayerScreen(
                onNavigateToEqualizer = {
                    navController.navigate("equalizer")
                }
            )
        }
        
        composable("equalizer") {
            EqualizerScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
