package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.repository.AudioRepository
import javax.inject.Inject

/**
 * Use case for downloading an audio track for offline playback.
 */
class DownloadTrackUseCase @Inject constructor(
    private val audioRepository: AudioRepository
) {
    suspend operator fun invoke(trackId: String): Result<String> {
        return audioRepository.downloadTrack(trackId)
    }
}
