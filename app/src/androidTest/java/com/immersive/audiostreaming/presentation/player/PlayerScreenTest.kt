package com.immersive.audiostreaming.presentation.player

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.PlaybackState
import com.immersive.audiostreaming.domain.usecase.GetAllTracksUseCase
import com.immersive.audiostreaming.domain.usecase.PlayAudioUseCase
import com.immersive.audiostreaming.presentation.theme.ImmersiveAudioStreamingTheme
import com.immersive.audiostreaming.service.playback.PlaybackController
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI tests for PlayerScreen.
 * Tests user interactions and UI state.
 */
@RunWith(AndroidJUnit4::class)
class PlayerScreenTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    private lateinit var playAudioUseCase: PlayAudioUseCase
    private lateinit var getAllTracksUseCase: GetAllTracksUseCase
    private lateinit var playbackController: PlaybackController
    private lateinit var viewModel: PlayerViewModel
    
    private val playbackStateFlow = MutableStateFlow(PlaybackState())
    
    @Before
    fun setup() {
        playAudioUseCase = mockk(relaxed = true)
        getAllTracksUseCase = mockk()
        playbackController = mockk(relaxed = true)
        
        every { getAllTracksUseCase() } returns flowOf(emptyList())
        every { playbackController.playbackState } returns playbackStateFlow
        every { playbackController.getCurrentPosition() } returns 0L
        
        viewModel = PlayerViewModel(
            playAudioUseCase,
            getAllTracksUseCase,
            playbackController
        )
    }
    
    @Test
    fun playerScreen_displaysNowPlayingTitle() {
        composeTestRule.setContent {
            ImmersiveAudioStreamingTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
        
        composeTestRule
            .onNodeWithText("Now Playing")
            .assertIsDisplayed()
    }
    
    @Test
    fun playerScreen_playPauseButton_isClickable() {
        composeTestRule.setContent {
            ImmersiveAudioStreamingTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
        
        // Find and click play/pause button
        composeTestRule
            .onNodeWithContentDescription("Play")
            .assertIsDisplayed()
            .performClick()
        
        verify { playbackController.togglePlayPause() }
    }
    
    @Test
    fun playerScreen_displaysTrackInfo_whenTrackIsPlaying() {
        val testTrack = AudioTrack(
            id = "1",
            title = "Test Song",
            artist = "Test Artist",
            albumArt = null,
            duration = 180000,
            streamUrl = "https://example.com/track.m3u8"
        )
        
        playbackStateFlow.value = PlaybackState(
            isPlaying = true,
            currentTrack = testTrack
        )
        
        composeTestRule.setContent {
            ImmersiveAudioStreamingTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
        
        composeTestRule
            .onNodeWithText("Test Song")
            .assertIsDisplayed()
        
        composeTestRule
            .onNodeWithText("Test Artist")
            .assertIsDisplayed()
    }
    
    @Test
    fun playerScreen_nextButton_callsSkipToNext() {
        composeTestRule.setContent {
            ImmersiveAudioStreamingTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
        
        composeTestRule
            .onNodeWithContentDescription("Next")
            .performClick()
        
        verify { playbackController.skipToNext() }
    }
    
    @Test
    fun playerScreen_previousButton_callsSkipToPrevious() {
        composeTestRule.setContent {
            ImmersiveAudioStreamingTheme {
                PlayerScreen(viewModel = viewModel)
            }
        }
        
        composeTestRule
            .onNodeWithContentDescription("Previous")
            .performClick()
        
        verify { playbackController.skipToPrevious() }
    }
}
