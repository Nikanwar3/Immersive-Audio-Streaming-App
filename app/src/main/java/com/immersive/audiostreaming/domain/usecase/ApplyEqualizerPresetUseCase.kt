package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.model.EqualizerPreset
import com.immersive.audiostreaming.domain.repository.EqualizerRepository
import javax.inject.Inject

/**
 * Use case for applying an equalizer preset.
 * Handles the business logic for switching between presets.
 */
class ApplyEqualizerPresetUseCase @Inject constructor(
    private val equalizerRepository: EqualizerRepository
) {
    suspend operator fun invoke(presetId: String): Result<Unit> {
        return try {
            equalizerRepository.applyPreset(presetId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
