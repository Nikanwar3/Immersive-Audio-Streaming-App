package com.immersive.audiostreaming.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.immersive.audiostreaming.domain.model.AudioTrack

/**
 * Room entity for storing audio tracks in local database.
 */
@Entity(tableName = "audio_tracks")
data class AudioTrackEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val artist: String,
    val albumArt: String?,
    val duration: Long,
    val streamUrl: String,
    val localPath: String?,
    val isDownloaded: Boolean,
    val playlistId: String?
)

/**
 * Extension function to convert entity to domain model.
 */
fun AudioTrackEntity.toDomain(): AudioTrack {
    return AudioTrack(
        id = id,
        title = title,
        artist = artist,
        albumArt = albumArt,
        duration = duration,
        streamUrl = streamUrl,
        localPath = localPath,
        isDownloaded = isDownloaded,
        playlistId = playlistId
    )
}

/**
 * Extension function to convert domain model to entity.
 */
fun AudioTrack.toEntity(): AudioTrackEntity {
    return AudioTrackEntity(
        id = id,
        title = title,
        artist = artist,
        albumArt = albumArt,
        duration = duration,
        streamUrl = streamUrl,
        localPath = localPath,
        isDownloaded = isDownloaded,
        playlistId = playlistId
    )
}
