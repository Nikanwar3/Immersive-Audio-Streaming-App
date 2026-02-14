package com.immersive.audiostreaming.presentation.player

import app.cash.turbine.test
import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.PlaybackState
import com.immersive.audiostreaming.domain.usecase.GetAllTracksUseCase
import com.immersive.audiostreaming.domain.usecase.PlayAudioUseCase
import com.immersive.audiostreaming.service.playback.PlaybackController
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Unit tests for PlayerViewModel.
 * Tests playback state management and user interactions.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class PlayerViewModelTest {
    
    private lateinit var viewModel: PlayerViewModel
    private lateinit var playAudioUseCase: PlayAudioUseCase
    private lateinit var getAllTracksUseCase: GetAllTracksUseCase
    private lateinit var playbackController: PlaybackController
    
    private val testDispatcher = StandardTestDispatcher()
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        
        playAudioUseCase = mockk()
        getAllTracksUseCase = mockk()
        playbackController = mockk(relaxed = true)
        
        // Mock playback controller state flow
        every { playbackController.playbackState } returns flowOf(PlaybackState())
        every { playbackController.getCurrentPosition() } returns 0L
        
        viewModel = PlayerViewModel(
            playAudioUseCase,
            getAllTracksUseCase,
            playbackController
        )
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `initial state should be loading`() = runTest {
        // Mock empty tracks
        every { getAllTracksUseCase() } returns flowOf(emptyList())
        
        viewModel.uiState.test {
            val state = awaitItem()
            assertTrue(state.isLoading)
            assertEquals(emptyList(), state.tracks)
        }
    }
    
    @Test
    fun `playTrack should call playbackController`() = runTest {
        val track = AudioTrack(
            id = "1",
            title = "Test Track",
            artist = "Test Artist",
            albumArt = null,
            duration = 180000,
            streamUrl = "https://example.com/track.m3u8"
        )
        
        viewModel.playTrack(track)
        advanceUntilIdle()
        
        verify { playbackController.playTrack(track) }
    }
    
    @Test
    fun `togglePlayPause should call playbackController`() {
        viewModel.togglePlayPause()
        
        verify { playbackController.togglePlayPause() }
    }
    
    @Test
    fun `skipToNext should call playbackController`() {
        viewModel.skipToNext()
        
        verify { playbackController.skipToNext() }
    }
    
    @Test
    fun `skipToPrevious should call playbackController`() {
        viewModel.skipToPrevious()
        
        verify { playbackController.skipToPrevious() }
    }
    
    @Test
    fun `seekTo should call playbackController with correct position`() {
        val position = 60000L
        
        viewModel.seekTo(position)
        
        verify { playbackController.seekTo(position) }
    }
    
    @Test
    fun `toggleShuffle should call playbackController`() {
        viewModel.toggleShuffle()
        
        verify { playbackController.toggleShuffle() }
    }
}
