package com.immersive.audiostreaming.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.immersive.audiostreaming.domain.model.EqualizerPreset

/**
 * Room entity for storing equalizer presets.
 */
@Entity(tableName = "equalizer_presets")
data class EqualizerPresetEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val isCustom: Boolean,
    val band1: Float,
    val band2: Float,
    val band3: Float,
    val band4: Float,
    val band5: Float,
    val bassBoost: Int
)

fun EqualizerPresetEntity.toDomain(): EqualizerPreset {
    return EqualizerPreset(
        id = id,
        name = name,
        isCustom = isCustom,
        band1 = band1,
        band2 = band2,
        band3 = band3,
        band4 = band4,
        band5 = band5,
        bassBoost = bassBoost
    )
}

fun EqualizerPreset.toEntity(): EqualizerPresetEntity {
    return EqualizerPresetEntity(
        id = id,
        name = name,
        isCustom = isCustom,
        band1 = band1,
        band2 = band2,
        band3 = band3,
        band4 = band4,
        band5 = band5,
        bassBoost = bassBoost
    )
}
