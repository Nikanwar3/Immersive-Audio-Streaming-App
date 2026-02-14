package com.immersive.audiostreaming.domain.usecase

import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.repository.AudioRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Unit tests for PlayAudioUseCase.
 */
class PlayAudioUseCaseTest {
    
    private lateinit var useCase: PlayAudioUseCase
    private lateinit var repository: AudioRepository
    
    @Before
    fun setup() {
        repository = mockk()
        useCase = PlayAudioUseCase(repository)
    }
    
    @Test
    fun `invoke should return success with track`() = runTest {
        val trackId = "test-track-1"
        val expectedTrack = AudioTrack(
            id = trackId,
            title = "Test Track",
            artist = "Test Artist",
            albumArt = null,
            duration = 180000,
            streamUrl = "https://example.com/track.m3u8"
        )
        
        coEvery { repository.getTrackById(trackId) } returns flowOf(expectedTrack)
        
        val result = useCase(trackId)
        
        assertTrue(result.isSuccess)
        assertEquals(expectedTrack, result.getOrNull())
    }
    
    @Test
    fun `invoke should return failure on exception`() = runTest {
        val trackId = "invalid-track"
        
        coEvery { repository.getTrackById(trackId) } throws Exception("Track not found")
        
        val result = useCase(trackId)
        
        assertTrue(result.isFailure)
    }
}
