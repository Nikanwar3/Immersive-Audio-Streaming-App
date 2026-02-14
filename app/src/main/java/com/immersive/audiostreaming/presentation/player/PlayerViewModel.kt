package com.immersive.audiostreaming.presentation.player

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.PlaybackState
import com.immersive.audiostreaming.domain.usecase.GetAllTracksUseCase
import com.immersive.audiostreaming.domain.usecase.PlayAudioUseCase
import com.immersive.audiostreaming.service.playback.PlaybackController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for the audio player screen.
 * Manages playback state and user interactions.
 * 
 * Follows MVVM pattern with:
 * - StateFlow for reactive UI updates
 * - Use cases for business logic
 * - PlaybackController for player operations
 */
@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playAudioUseCase: PlayAudioUseCase,
    private val getAllTracksUseCase: GetAllTracksUseCase,
    private val playbackController: PlaybackController
) : ViewModel() {
    
    // Playback state from controller
    val playbackState: StateFlow<PlaybackState> = playbackController.playbackState
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = PlaybackState()
        )
    
    // UI state
    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()
    
    // Current position updates
    private val _currentPosition = MutableStateFlow(0L)
    val currentPosition: StateFlow<Long> = _currentPosition.asStateFlow()
    
    init {
        loadTracks()
        startPositionUpdates()
    }
    
    private fun loadTracks() {
        viewModelScope.launch {
            getAllTracksUseCase()
                .catch { error ->
                    _uiState.update { it.copy(error = error.message) }
                }
                .collect { tracks ->
                    _uiState.update { it.copy(tracks = tracks, isLoading = false) }
                }
        }
    }
    
    private fun startPositionUpdates() {
        viewModelScope.launch {
            while (true) {
                if (playbackState.value.isPlaying) {
                    _currentPosition.value = playbackController.getCurrentPosition()
                }
                kotlinx.coroutines.delay(1000) // Update every second
            }
        }
    }
    
    fun playTrack(track: AudioTrack) {
        viewModelScope.launch {
            playbackController.playTrack(track)
        }
    }
    
    fun playQueue(tracks: List<AudioTrack>, startIndex: Int) {
        viewModelScope.launch {
            playbackController.playQueue(tracks, startIndex)
        }
    }
    
    fun togglePlayPause() {
        playbackController.togglePlayPause()
    }
    
    fun skipToNext() {
        playbackController.skipToNext()
    }
    
    fun skipToPrevious() {
        playbackController.skipToPrevious()
    }
    
    fun seekTo(positionMs: Long) {
        playbackController.seekTo(positionMs)
    }
    
    fun toggleShuffle() {
        playbackController.toggleShuffle()
    }
    
    fun cycleRepeatMode() {
        val currentMode = playbackState.value.repeatMode
        val nextMode = when (currentMode) {
            com.immersive.audiostreaming.domain.model.RepeatMode.OFF -> 
                com.immersive.audiostreaming.domain.model.RepeatMode.ALL
            com.immersive.audiostreaming.domain.model.RepeatMode.ALL -> 
                com.immersive.audiostreaming.domain.model.RepeatMode.ONE
            com.immersive.audiostreaming.domain.model.RepeatMode.ONE -> 
                com.immersive.audiostreaming.domain.model.RepeatMode.OFF
        }
        playbackController.setRepeatMode(nextMode)
    }
    
    fun setPlaybackSpeed(speed: Float) {
        playbackController.setPlaybackSpeed(speed)
    }
    
    override fun onCleared() {
        super.onCleared()
        playbackController.release()
    }
}

/**
 * UI state for the player screen.
 */
data class PlayerUiState(
    val tracks: List<AudioTrack> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
