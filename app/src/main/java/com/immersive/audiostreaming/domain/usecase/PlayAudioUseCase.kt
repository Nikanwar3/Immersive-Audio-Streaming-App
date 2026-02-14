package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.repository.AudioRepository
import javax.inject.Inject

/**
 * Use case for playing an audio track.
 * Encapsulates the business logic for initiating audio playback.
 */
class PlayAudioUseCase @Inject constructor(
    private val audioRepository: AudioRepository
) {
    suspend operator fun invoke(trackId: String): Result<AudioTrack> {
        return try {
            val track = audioRepository.getTrackById(trackId)
            // Additional business logic can be added here
            // e.g., analytics, validation, etc.
            Result.success(track as AudioTrack)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
