package com.immersive.audiostreaming.domain.repository

import com.immersive.audiostreaming.domain.model.EqualizerPreset
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for equalizer and audio effects operations.
 */
interface EqualizerRepository {
    
    fun getAllPresets(): Flow<List<EqualizerPreset>>
    fun getPresetById(id: String): Flow<EqualizerPreset?>
    fun getCurrentPreset(): Flow<EqualizerPreset?>
    
    suspend fun savePreset(preset: EqualizerPreset)
    suspend fun deletePreset(presetId: String)
    suspend fun applyPreset(presetId: String)
    
    suspend fun updateBandLevel(bandIndex: Int, level: Float)
    suspend fun updateBassBoost(strength: Int)
}
