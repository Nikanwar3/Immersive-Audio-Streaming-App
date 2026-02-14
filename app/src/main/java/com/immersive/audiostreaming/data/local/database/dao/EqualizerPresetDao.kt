package com.immersive.audiostreaming.data.local.database.dao

import androidx.room.*
import com.immersive.audiostreaming.data.local.database.entity.EqualizerPresetEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for equalizer presets.
 */
@Dao
interface EqualizerPresetDao {
    
    @Query("SELECT * FROM equalizer_presets ORDER BY isCustom DESC, name ASC")
    fun getAllPresets(): Flow<List<EqualizerPresetEntity>>
    
    @Query("SELECT * FROM equalizer_presets WHERE id = :presetId")
    fun getPresetById(presetId: String): Flow<EqualizerPresetEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPreset(preset: EqualizerPresetEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPresets(presets: List<EqualizerPresetEntity>)
    
    @Update
    suspend fun updatePreset(preset: EqualizerPresetEntity)
    
    @Query("DELETE FROM equalizer_presets WHERE id = :presetId AND isCustom = 1")
    suspend fun deleteCustomPreset(presetId: String)
}
