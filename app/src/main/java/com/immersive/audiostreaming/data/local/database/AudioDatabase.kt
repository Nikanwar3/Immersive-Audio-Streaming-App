package com.immersive.audiostreaming.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.immersive.audiostreaming.data.local.database.dao.AudioTrackDao
import com.immersive.audiostreaming.data.local.database.dao.EqualizerPresetDao
import com.immersive.audiostreaming.data.local.database.dao.PlaylistDao
import com.immersive.audiostreaming.data.local.database.entity.AudioTrackEntity
import com.immersive.audiostreaming.data.local.database.entity.EqualizerPresetEntity
import com.immersive.audiostreaming.data.local.database.entity.PlaylistEntity

/**
 * Room database for the audio streaming app.
 * Contains tables for tracks, playlists, and equalizer presets.
 */
@Database(
    entities = [
        AudioTrackEntity::class,
        PlaylistEntity::class,
        EqualizerPresetEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AudioDatabase : RoomDatabase() {
    abstract fun audioTrackDao(): AudioTrackDao
    abstract fun playlistDao(): PlaylistDao
    abstract fun equalizerPresetDao(): EqualizerPresetDao
    
    companion object {
        const val DATABASE_NAME = "immersive_audio_db"
    }
}
