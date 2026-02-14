package com.immersive.audiostreaming.domain.model

/**
 * Represents the current playback state of the audio player.
 */
data class PlaybackState(
    val isPlaying: Boolean = false,
    val currentTrack: AudioTrack? = null,
    val currentPosition: Long = 0L,
    val duration: Long = 0L,
    val isBuffering: Boolean = false,
    val playbackSpeed: Float = 1.0f,
    val repeatMode: RepeatMode = RepeatMode.OFF,
    val shuffleEnabled: Boolean = false
)

enum class RepeatMode {
    OFF, ONE, ALL
}
