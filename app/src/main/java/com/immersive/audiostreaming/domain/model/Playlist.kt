package com.immersive.audiostreaming.domain.model

/**
 * Domain model for a playlist containing multiple audio tracks.
 */
data class Playlist(
    val id: String,
    val name: String,
    val description: String?,
    val coverArt: String?,
    val trackCount: Int,
    val createdAt: Long,
    val updatedAt: Long
)
