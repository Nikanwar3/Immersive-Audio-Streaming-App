package com.immersive.audiostreaming.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.immersive.audiostreaming.domain.model.Playlist

/**
 * Room entity for storing playlists in local database.
 */
@Entity(tableName = "playlists")
data class PlaylistEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String?,
    val coverArt: String?,
    val trackCount: Int,
    val createdAt: Long,
    val updatedAt: Long
)

fun PlaylistEntity.toDomain(): Playlist {
    return Playlist(
        id = id,
        name = name,
        description = description,
        coverArt = coverArt,
        trackCount = trackCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Playlist.toEntity(): PlaylistEntity {
    return PlaylistEntity(
        id = id,
        name = name,
        description = description,
        coverArt = coverArt,
        trackCount = trackCount,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
