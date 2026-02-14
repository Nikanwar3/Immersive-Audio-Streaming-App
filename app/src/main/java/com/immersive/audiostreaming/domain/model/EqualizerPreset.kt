package com.immersive.audiostreaming.domain.model

/**
 * Domain model for equalizer preset.
 * Contains 5-band equalizer settings.
 */
data class EqualizerPreset(
    val id: String,
    val name: String,
    val isCustom: Boolean,
    val band1: Float, // 60 Hz
    val band2: Float, // 230 Hz
    val band3: Float, // 910 Hz
    val band4: Float, // 3600 Hz
    val band5: Float, // 14000 Hz
    val bassBoost: Int = 0 // 0-1000
) {
    companion object {
        fun cinema() = EqualizerPreset(
            id = "preset_cinema",
            name = "Cinema",
            isCustom = false,
            band1 = 3f,
            band2 = 5f,
            band3 = 2f,
            band4 = 4f,
            band5 = 3f,
            bassBoost = 500
        )

        fun music() = EqualizerPreset(
            id = "preset_music",
            name = "Music",
            isCustom = false,
            band1 = 4f,
            band2 = 3f,
            band3 = 0f,
            band4 = 3f,
            band5 = 4f,
            bassBoost = 300
        )

        fun podcast() = EqualizerPreset(
            id = "preset_podcast",
            name = "Podcast",
            isCustom = false,
            band1 = -2f,
            band2 = 2f,
            band3 = 4f,
            band4 = 3f,
            band5 = 0f,
            bassBoost = 0
        )

        fun flat() = EqualizerPreset(
            id = "preset_flat",
            name = "Flat",
            isCustom = false,
            band1 = 0f,
            band2 = 0f,
            band3 = 0f,
            band4 = 0f,
            band5 = 0f,
            bassBoost = 0
        )
    }
}
