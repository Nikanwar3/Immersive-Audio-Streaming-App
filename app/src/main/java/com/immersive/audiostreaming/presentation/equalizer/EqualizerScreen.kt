package com.immersive.audiostreaming.presentation.equalizer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.immersive.audiostreaming.domain.model.EqualizerPreset

/**
 * Equalizer control screen with Jetpack Compose.
 * 
 * Features:
 * - Preset selection (Cinema, Music, Podcast, Flat)
 * - 5-band equalizer sliders
 * - Bass boost control
 * - Real-time audio effect application
 */
@Composable
fun EqualizerScreen(
    viewModel: EqualizerViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Equalizer") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp)
        ) {
            // Preset Selection
            Text(
                text = "Presets",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            PresetSelector(
                presets = uiState.presets,
                currentPreset = uiState.currentPreset,
                onPresetSelected = { viewModel.applyPreset(it) }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 5-Band Equalizer
            Text(
                text = "Equalizer",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            EqualizerBands(
                preset = uiState.currentPreset,
                onBandChanged = { band, level ->
                    viewModel.updateBand(band, level)
                }
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Bass Boost
            Text(
                text = "Bass Boost",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            BassBoostControl(
                strength = uiState.currentPreset.bassBoost,
                onStrengthChanged = { viewModel.updateBassBoost(it) }
            )
        }
    }
}

@Composable
private fun PresetSelector(
    presets: List<EqualizerPreset>,
    currentPreset: EqualizerPreset,
    onPresetSelected: (EqualizerPreset) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(presets) { preset ->
            FilterChip(
                selected = preset.id == currentPreset.id,
                onClick = { onPresetSelected(preset) },
                label = { Text(preset.name) }
            )
        }
    }
}

@Composable
private fun EqualizerBands(
    preset: EqualizerPreset,
    onBandChanged: (Int, Float) -> Unit
) {
    val bandLabels = listOf("60 Hz", "230 Hz", "910 Hz", "3.6 kHz", "14 kHz")
    val bandValues = listOf(
        preset.band1,
        preset.band2,
        preset.band3,
        preset.band4,
        preset.band5
    )
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        bandLabels.forEachIndexed { index, label ->
            EqualizerBandSlider(
                label = label,
                value = bandValues[index],
                onValueChange = { onBandChanged(index, it) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun EqualizerBandSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = String.format("%.1f", value),
            style = MaterialTheme.typography.bodySmall
        )
        
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = -10f..10f,
            modifier = Modifier
                .height(200.dp)
                .width(48.dp),
            // Vertical slider would require custom implementation
            // For now, this is horizontal - in production, implement vertical slider
        )
        
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
private fun BassBoostControl(
    strength: Int,
    onStrengthChanged: (Int) -> Unit
) {
    var sliderValue by remember { mutableFloatStateOf(strength.toFloat()) }
    
    Column {
        Text(
            text = "Strength: $strength",
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Slider(
            value = sliderValue,
            onValueChange = { 
                sliderValue = it
            },
            onValueChangeFinished = {
                onStrengthChanged(sliderValue.toInt())
            },
            valueRange = 0f..1000f,
            steps = 99
        )
    }
}
