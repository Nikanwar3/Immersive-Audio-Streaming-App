package com.immersive.audiostreaming.domain.model

/**
 * Domain model representing an audio track.
 * This is the core entity used throughout the app.
 */
data class AudioTrack(
    val id: String,
    val title: String,
    val artist: String,
    val albumArt: String?,
    val duration: Long, // in milliseconds
    val streamUrl: String,
    val localPath: String? = null,
    val isDownloaded: Boolean = false,
    val playlistId: String? = null
)
