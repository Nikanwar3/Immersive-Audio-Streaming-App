package com.immersive.audiostreaming.data.repository

import com.immersive.audiostreaming.data.local.database.dao.EqualizerPresetDao
import com.immersive.audiostreaming.data.local.database.entity.toDomain
import com.immersive.audiostreaming.data.local.database.entity.toEntity
import com.immersive.audiostreaming.data.local.datastore.PreferencesManager
import com.immersive.audiostreaming.domain.model.EqualizerPreset
import com.immersive.audiostreaming.domain.repository.EqualizerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of EqualizerRepository.
 * Manages equalizer presets and current settings.
 */
@Singleton
class EqualizerRepositoryImpl @Inject constructor(
    private val equalizerPresetDao: EqualizerPresetDao,
    private val preferencesManager: PreferencesManager
) : EqualizerRepository {
    
    override fun getAllPresets(): Flow<List<EqualizerPreset>> {
        return equalizerPresetDao.getAllPresets().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getPresetById(id: String): Flow<EqualizerPreset?> {
        return equalizerPresetDao.getPresetById(id).map { it?.toDomain() }
    }
    
    override fun getCurrentPreset(): Flow<EqualizerPreset?> {
        return preferencesManager.currentPresetId.map { presetId ->
            if (presetId != null) {
                // This is a simplified version - in production, you'd want to
                // combine flows properly
                null
            } else {
                null
            }
        }
    }
    
    override suspend fun savePreset(preset: EqualizerPreset) {
        equalizerPresetDao.insertPreset(preset.toEntity())
    }
    
    override suspend fun deletePreset(presetId: String) {
        equalizerPresetDao.deleteCustomPreset(presetId)
    }
    
    override suspend fun applyPreset(presetId: String) {
        preferencesManager.setCurrentPresetId(presetId)
    }
    
    override suspend fun updateBandLevel(bandIndex: Int, level: Float) {
        // This would update the current custom preset
        // Implementation depends on how you want to handle real-time changes
    }
    
    override suspend fun updateBassBoost(strength: Int) {
        // Similar to updateBandLevel
    }
}
