package com.immersive.audiostreaming.service.playback

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import androidx.media3.exoplayer.ExoPlayer
import com.immersive.audiostreaming.domain.model.EqualizerPreset
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages audio effects (equalizer and bass boost) for ExoPlayer.
 * Provides real-time audio effect application.
 * 
 * Features:
 * - 5-band equalizer
 * - Bass boost effect
 * - Preset management
 * - Real-time effect updates
 */
@Singleton
class AudioEffectsManager @Inject constructor() {
    
    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private var currentPreset: EqualizerPreset? = null
    
    companion object {
        // Equalizer band frequencies (in Hz)
        private val BAND_FREQUENCIES = arrayOf(60, 230, 910, 3600, 14000)
        
        // Equalizer band range
        private const val MIN_BAND_LEVEL = -1000 // -10 dB
        private const val MAX_BAND_LEVEL = 1000  // +10 dB
    }
    
    /**
     * Attach audio effects to the ExoPlayer instance.
     */
    fun attachToPlayer(player: ExoPlayer) {
        try {
            val audioSessionId = player.audioSessionId
            
            // Initialize equalizer
            equalizer = Equalizer(0, audioSessionId).apply {
                enabled = true
            }
            
            // Initialize bass boost
            bassBoost = BassBoost(0, audioSessionId).apply {
                enabled = true
            }
            
            // Apply current preset if available
            currentPreset?.let { applyPreset(it) }
            
        } catch (e: Exception) {
            // Handle initialization error
            e.printStackTrace()
        }
    }
    
    /**
     * Apply an equalizer preset.
     */
    fun applyPreset(preset: EqualizerPreset) {
        currentPreset = preset
        
        equalizer?.let { eq ->
            try {
                // Apply 5-band equalizer settings
                setBandLevel(0, preset.band1)
                setBandLevel(1, preset.band2)
                setBandLevel(2, preset.band3)
                setBandLevel(3, preset.band4)
                setBandLevel(4, preset.band5)
                
                // Apply bass boost
                setBassBoost(preset.bassBoost)
                
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
    
    /**
     * Set individual band level.
     * @param bandIndex Band index (0-4)
     * @param level Level in dB (-10 to +10)
     */
    fun setBandLevel(bandIndex: Int, level: Float) {
        equalizer?.let { eq ->
            if (bandIndex in 0 until eq.numberOfBands) {
                // Convert dB to millibels
                val levelInMillibels = (level * 100).toInt().coerceIn(MIN_BAND_LEVEL, MAX_BAND_LEVEL)
                eq.setBandLevel(bandIndex.toShort(), levelInMillibels.toShort())
            }
        }
    }
    
    /**
     * Set bass boost strength.
     * @param strength Strength value (0-1000)
     */
    fun setBassBoost(strength: Int) {
        bassBoost?.let { bass ->
            val coercedStrength = strength.coerceIn(0, 1000).toShort()
            bass.setStrength(coercedStrength)
        }
    }
    
    /**
     * Get current equalizer settings.
     */
    fun getCurrentSettings(): EqualizerPreset? {
        return currentPreset
    }
    
    /**
     * Enable or disable all effects.
     */
    fun setEnabled(enabled: Boolean) {
        equalizer?.enabled = enabled
        bassBoost?.enabled = enabled
    }
    
    /**
     * Release audio effects resources.
     */
    fun release() {
        equalizer?.release()
        bassBoost?.release()
        equalizer = null
        bassBoost = null
    }
}
