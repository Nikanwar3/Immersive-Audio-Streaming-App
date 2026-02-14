package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.repository.EqualizerRepository
import javax.inject.Inject

/**
 * Use case for updating individual equalizer band levels.
 */
class UpdateEqualizerBandUseCase @Inject constructor(
    private val equalizerRepository: EqualizerRepository
) {
    suspend operator fun invoke(bandIndex: Int, level: Float): Result<Unit> {
        return try {
            require(bandIndex in 0..4) { "Band index must be between 0 and 4" }
            require(level in -10f..10f) { "Level must be between -10 and 10" }
            
            equalizerRepository.updateBandLevel(bandIndex, level)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
