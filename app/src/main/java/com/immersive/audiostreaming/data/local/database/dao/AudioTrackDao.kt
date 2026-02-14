package com.immersive.audiostreaming.data.local.database.dao

import androidx.room.*
import com.immersive.audiostreaming.data.local.database.entity.AudioTrackEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for audio tracks.
 * Provides reactive database queries using Flow.
 */
@Dao
interface AudioTrackDao {
    
    @Query("SELECT * FROM audio_tracks ORDER BY title ASC")
    fun getAllTracks(): Flow<List<AudioTrackEntity>>
    
    @Query("SELECT * FROM audio_tracks WHERE id = :trackId")
    fun getTrackById(trackId: String): Flow<AudioTrackEntity?>
    
    @Query("SELECT * FROM audio_tracks WHERE playlistId = :playlistId ORDER BY title ASC")
    fun getTracksByPlaylist(playlistId: String): Flow<List<AudioTrackEntity>>
    
    @Query("SELECT * FROM audio_tracks WHERE isDownloaded = 1")
    fun getDownloadedTracks(): Flow<List<AudioTrackEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: AudioTrackEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracks(tracks: List<AudioTrackEntity>)
    
    @Update
    suspend fun updateTrack(track: AudioTrackEntity)
    
    @Query("DELETE FROM audio_tracks WHERE id = :trackId")
    suspend fun deleteTrack(trackId: String)
    
    @Query("DELETE FROM audio_tracks")
    suspend fun deleteAllTracks()
}
