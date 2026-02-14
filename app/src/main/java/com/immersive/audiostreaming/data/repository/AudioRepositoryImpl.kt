package com.immersive.audiostreaming.data.repository

import com.immersive.audiostreaming.data.local.database.dao.AudioTrackDao
import com.immersive.audiostreaming.data.local.database.dao.PlaylistDao
import com.immersive.audiostreaming.data.local.database.entity.toDomain
import com.immersive.audiostreaming.data.local.database.entity.toEntity
import com.immersive.audiostreaming.data.remote.api.AudioApiService
import com.immersive.audiostreaming.data.remote.dto.toDomain
import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.Playlist
import com.immersive.audiostreaming.domain.repository.AudioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of AudioRepository.
 * Coordinates between local database and remote API.
 * Follows single source of truth pattern with Room as the source.
 */
@Singleton
class AudioRepositoryImpl @Inject constructor(
    private val audioTrackDao: AudioTrackDao,
    private val playlistDao: PlaylistDao,
    private val apiService: AudioApiService
) : AudioRepository {
    
    // Track operations
    override fun getAllTracks(): Flow<List<AudioTrack>> {
        return audioTrackDao.getAllTracks().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getTrackById(id: String): Flow<AudioTrack?> {
        return audioTrackDao.getTrackById(id).map { it?.toDomain() }
    }
    
    override fun getTracksByPlaylist(playlistId: String): Flow<List<AudioTrack>> {
        return audioTrackDao.getTracksByPlaylist(playlistId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun insertTrack(track: AudioTrack) {
        audioTrackDao.insertTrack(track.toEntity())
    }
    
    override suspend fun deleteTrack(trackId: String) {
        audioTrackDao.deleteTrack(trackId)
    }
    
    override suspend fun updateTrack(track: AudioTrack) {
        audioTrackDao.updateTrack(track.toEntity())
    }
    
    // Playlist operations
    override fun getAllPlaylists(): Flow<List<Playlist>> {
        return playlistDao.getAllPlaylists().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun getPlaylistById(id: String): Flow<Playlist?> {
        return playlistDao.getPlaylistById(id).map { it?.toDomain() }
    }
    
    override suspend fun insertPlaylist(playlist: Playlist) {
        playlistDao.insertPlaylist(playlist.toEntity())
    }
    
    override suspend fun deletePlaylist(playlistId: String) {
        playlistDao.deletePlaylist(playlistId)
    }
    
    override suspend fun updatePlaylist(playlist: Playlist) {
        playlistDao.updatePlaylist(playlist.toEntity())
    }
    
    // Remote operations
    override suspend fun fetchRemoteTracks(): Result<List<AudioTrack>> {
        return try {
            val response = apiService.getAllTracks()
            if (response.isSuccessful && response.body() != null) {
                val tracks = response.body()!!.map { it.toDomain() }
                // Cache tracks locally
                audioTrackDao.insertTracks(tracks.map { it.toEntity() })
                Result.success(tracks)
            } else {
                Result.failure(Exception("Failed to fetch tracks: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun fetchRemotePlaylists(): Result<List<Playlist>> {
        // Implement when playlist API is available
        return Result.success(emptyList())
    }
    
    // Download operations
    override suspend fun downloadTrack(trackId: String): Result<String> {
        // This will be handled by WorkManager
        // For now, return a placeholder
        return Result.success("Download initiated for track: $trackId")
    }
    
    override fun getDownloadProgress(trackId: String): Flow<Int> {
        return flow {
            // This will be implemented with WorkManager
            emit(0)
        }
    }
}
