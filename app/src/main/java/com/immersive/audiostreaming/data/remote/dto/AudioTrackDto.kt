package com.immersive.audiostreaming.data.remote.dto

import com.google.gson.annotations.SerializedName
import com.immersive.audiostreaming.domain.model.AudioTrack

/**
 * Data Transfer Object for audio track from remote API.
 */
data class AudioTrackDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    @SerializedName("artist")
    val artist: String,
    @SerializedName("album_art")
    val albumArt: String?,
    @SerializedName("duration")
    val duration: Long,
    @SerializedName("stream_url")
    val streamUrl: String,
    @SerializedName("playlist_id")
    val playlistId: String?
)

/**
 * Convert DTO to domain model.
 */
fun AudioTrackDto.toDomain(): AudioTrack {
    return AudioTrack(
        id = id,
        title = title,
        artist = artist,
        albumArt = albumArt,
        duration = duration,
        streamUrl = streamUrl,
        localPath = null,
        isDownloaded = false,
        playlistId = playlistId
    )
}
