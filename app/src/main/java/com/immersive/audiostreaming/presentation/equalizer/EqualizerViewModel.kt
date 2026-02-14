package com.immersive.audiostreaming.presentation.equalizer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.immersive.audiostreaming.domain.model.EqualizerPreset
import com.immersive.audiostreaming.domain.usecase.ApplyEqualizerPresetUseCase
import com.immersive.audiostreaming.domain.usecase.UpdateEqualizerBandUseCase
import com.immersive.audiostreaming.service.playback.AudioEffectsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the equalizer screen.
 * Manages equalizer presets and band adjustments.
 */
@HiltViewModel
class EqualizerViewModel @Inject constructor(
    private val applyEqualizerPresetUseCase: ApplyEqualizerPresetUseCase,
    private val updateEqualizerBandUseCase: UpdateEqualizerBandUseCase,
    private val audioEffectsManager: AudioEffectsManager
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(EqualizerUiState())
    val uiState: StateFlow<EqualizerUiState> = _uiState.asStateFlow()
    
    init {
        loadPresets()
    }
    
    private fun loadPresets() {
        val presets = listOf(
            EqualizerPreset.flat(),
            EqualizerPreset.cinema(),
            EqualizerPreset.music(),
            EqualizerPreset.podcast()
        )
        
        _uiState.update { it.copy(presets = presets, currentPreset = presets[0]) }
    }
    
    fun applyPreset(preset: EqualizerPreset) {
        viewModelScope.launch {
            applyEqualizerPresetUseCase(preset.id)
            audioEffectsManager.applyPreset(preset)
            _uiState.update { it.copy(currentPreset = preset) }
        }
    }
    
    fun updateBand(bandIndex: Int, level: Float) {
        viewModelScope.launch {
            updateEqualizerBandUseCase(bandIndex, level)
            audioEffectsManager.setBandLevel(bandIndex, level)
            
            // Update current preset to reflect changes
            val currentPreset = _uiState.value.currentPreset
            val updatedPreset = when (bandIndex) {
                0 -> currentPreset.copy(band1 = level)
                1 -> currentPreset.copy(band2 = level)
                2 -> currentPreset.copy(band3 = level)
                3 -> currentPreset.copy(band4 = level)
                4 -> currentPreset.copy(band5 = level)
                else -> currentPreset
            }
            
            _uiState.update { it.copy(currentPreset = updatedPreset) }
        }
    }
    
    fun updateBassBoost(strength: Int) {
        viewModelScope.launch {
            audioEffectsManager.setBassBoost(strength)
            val updatedPreset = _uiState.value.currentPreset.copy(bassBoost = strength)
            _uiState.update { it.copy(currentPreset = updatedPreset) }
        }
    }
}

/**
 * UI state for the equalizer screen.
 */
data class EqualizerUiState(
    val presets: List<EqualizerPreset> = emptyList(),
    val currentPreset: EqualizerPreset = EqualizerPreset.flat(),
    val isEnabled: Boolean = true
)
