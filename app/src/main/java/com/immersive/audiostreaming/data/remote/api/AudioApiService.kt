package com.immersive.audiostreaming.data.remote.api

import com.immersive.audiostreaming.data.remote.dto.AudioTrackDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit API service for audio streaming endpoints.
 * Define your backend API endpoints here.
 */
interface AudioApiService {
    
    @GET("tracks")
    suspend fun getAllTracks(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<List<AudioTrackDto>>
    
    @GET("tracks/{id}")
    suspend fun getTrackById(
        @Path("id") trackId: String
    ): Response<AudioTrackDto>
    
    @GET("playlists/{id}/tracks")
    suspend fun getPlaylistTracks(
        @Path("id") playlistId: String
    ): Response<List<AudioTrackDto>>
    
    @GET("search")
    suspend fun searchTracks(
        @Query("q") query: String
    ): Response<List<AudioTrackDto>>
}
