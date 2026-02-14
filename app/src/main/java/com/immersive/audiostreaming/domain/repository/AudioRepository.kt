package com.immersive.audiostreaming.domain.repository

import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.Playlist
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface defining audio data operations.
 * Follows the repository pattern for clean architecture.
 */
interface AudioRepository {
    
    // Track operations
    fun getAllTracks(): Flow<List<AudioTrack>>
    fun getTrackById(id: String): Flow<AudioTrack?>
    fun getTracksByPlaylist(playlistId: String): Flow<List<AudioTrack>>
    suspend fun insertTrack(track: AudioTrack)
    suspend fun deleteTrack(trackId: String)
    suspend fun updateTrack(track: AudioTrack)
    
    // Playlist operations
    fun getAllPlaylists(): Flow<List<Playlist>>
    fun getPlaylistById(id: String): Flow<Playlist?>
    suspend fun insertPlaylist(playlist: Playlist)
    suspend fun deletePlaylist(playlistId: String)
    suspend fun updatePlaylist(playlist: Playlist)
    
    // Remote operations
    suspend fun fetchRemoteTracks(): Result<List<AudioTrack>>
    suspend fun fetchRemotePlaylists(): Result<List<Playlist>>
    
    // Download operations
    suspend fun downloadTrack(trackId: String): Result<String>
    fun getDownloadProgress(trackId: String): Flow<Int>
}
