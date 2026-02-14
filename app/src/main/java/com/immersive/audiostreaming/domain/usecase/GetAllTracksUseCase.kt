package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.repository.AudioRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for retrieving all audio tracks.
 * Returns a Flow for reactive updates.
 */
class GetAllTracksUseCase @Inject constructor(
    private val audioRepository: AudioRepository
) {
    operator fun invoke(): Flow<List<AudioTrack>> {
        return audioRepository.getAllTracks()
    }
}
