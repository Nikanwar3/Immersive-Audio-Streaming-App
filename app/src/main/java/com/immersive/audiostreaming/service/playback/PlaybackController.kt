package com.immersive.audiostreaming.service.playback

import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import com.immersive.audiostreaming.domain.model.AudioTrack
import com.immersive.audiostreaming.domain.model.PlaybackState
import com.immersive.audiostreaming.domain.model.RepeatMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Controller for managing audio playback state and operations.
 * Provides a clean interface between the UI and ExoPlayer.
 */
@Singleton
class PlaybackController @Inject constructor() {
    
    private val _playbackState = MutableStateFlow(PlaybackState())
    val playbackState: StateFlow<PlaybackState> = _playbackState.asStateFlow()
    
    private var player: ExoPlayer? = null
    private var currentQueue: List<AudioTrack> = emptyList()
    
    /**
     * Initialize the controller with an ExoPlayer instance.
     */
    fun initialize(exoPlayer: ExoPlayer) {
        player = exoPlayer
        setupPlayerListeners()
    }
    
    private fun setupPlayerListeners() {
        player?.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                updatePlaybackState { copy(isPlaying = isPlaying) }
            }
            
            override fun onPlaybackStateChanged(state: Int) {
                val isBuffering = state == Player.STATE_BUFFERING
                updatePlaybackState { copy(isBuffering = isBuffering) }
            }
        })
    }
    
    /**
     * Play a specific track.
     */
    fun playTrack(track: AudioTrack) {
        player?.let { exoPlayer ->
            val mediaItem = MediaItem.Builder()
                .setUri(track.localPath ?: track.streamUrl)
                .setMediaId(track.id)
                .build()
            
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
            exoPlayer.play()
            
            updatePlaybackState { 
                copy(
                    currentTrack = track,
                    isPlaying = true
                )
            }
        }
    }
    
    /**
     * Play a queue of tracks starting at a specific index.
     */
    fun playQueue(tracks: List<AudioTrack>, startIndex: Int = 0) {
        currentQueue = tracks
        player?.let { exoPlayer ->
            val mediaItems = tracks.map { track ->
                MediaItem.Builder()
                    .setUri(track.localPath ?: track.streamUrl)
                    .setMediaId(track.id)
                    .build()
            }
            
            exoPlayer.setMediaItems(mediaItems, startIndex, 0)
            exoPlayer.prepare()
            exoPlayer.play()
            
            updatePlaybackState {
                copy(
                    currentTrack = tracks.getOrNull(startIndex),
                    isPlaying = true
                )
            }
        }
    }
    
    /**
     * Play or pause playback.
     */
    fun togglePlayPause() {
        player?.let { exoPlayer ->
            if (exoPlayer.isPlaying) {
                exoPlayer.pause()
            } else {
                exoPlayer.play()
            }
        }
    }
    
    /**
     * Skip to next track.
     */
    fun skipToNext() {
        player?.seekToNext()
    }
    
    /**
     * Skip to previous track.
     */
    fun skipToPrevious() {
        player?.seekToPrevious()
    }
    
    /**
     * Seek to a specific position.
     */
    fun seekTo(positionMs: Long) {
        player?.seekTo(positionMs)
    }
    
    /**
     * Set repeat mode.
     */
    fun setRepeatMode(mode: RepeatMode) {
        player?.let { exoPlayer ->
            exoPlayer.repeatMode = when (mode) {
                RepeatMode.OFF -> Player.REPEAT_MODE_OFF
                RepeatMode.ONE -> Player.REPEAT_MODE_ONE
                RepeatMode.ALL -> Player.REPEAT_MODE_ALL
            }
            updatePlaybackState { copy(repeatMode = mode) }
        }
    }
    
    /**
     * Toggle shuffle mode.
     */
    fun toggleShuffle() {
        player?.let { exoPlayer ->
            val newShuffleState = !exoPlayer.shuffleModeEnabled
            exoPlayer.shuffleModeEnabled = newShuffleState
            updatePlaybackState { copy(shuffleEnabled = newShuffleState) }
        }
    }
    
    /**
     * Set playback speed.
     */
    fun setPlaybackSpeed(speed: Float) {
        player?.setPlaybackSpeed(speed)
        updatePlaybackState { copy(playbackSpeed = speed) }
    }
    
    /**
     * Get current playback position.
     */
    fun getCurrentPosition(): Long {
        return player?.currentPosition ?: 0L
    }
    
    /**
     * Get current track duration.
     */
    fun getDuration(): Long {
        return player?.duration ?: 0L
    }
    
    /**
     * Release resources.
     */
    fun release() {
        player = null
    }
    
    private fun updatePlaybackState(update: PlaybackState.() -> PlaybackState) {
        _playbackState.value = _playbackState.value.update()
    }
}
