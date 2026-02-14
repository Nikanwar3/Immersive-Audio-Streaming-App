package com.immersive.audiostreaming.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

/**
 * DataStore manager for user preferences.
 * Handles persistent storage of app settings.
 */
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "audio_preferences")

@Singleton
class PreferencesManager @Inject constructor(
    private val context: Context
) {
    private val dataStore = context.dataStore
    
    companion object {
        val CURRENT_PRESET_ID = stringPreferencesKey("current_preset_id")
        val PLAYBACK_SPEED = floatPreferencesKey("playback_speed")
        val REPEAT_MODE = intPreferencesKey("repeat_mode")
        val SHUFFLE_ENABLED = booleanPreferencesKey("shuffle_enabled")
        val AUDIO_QUALITY = stringPreferencesKey("audio_quality")
        val DOWNLOAD_OVER_WIFI_ONLY = booleanPreferencesKey("download_wifi_only")
    }
    
    val currentPresetId: Flow<String?> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[CURRENT_PRESET_ID]
        }
    
    val playbackSpeed: Flow<Float> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[PLAYBACK_SPEED] ?: 1.0f
        }
    
    val repeatMode: Flow<Int> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[REPEAT_MODE] ?: 0
        }
    
    val shuffleEnabled: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            preferences[SHUFFLE_ENABLED] ?: false
        }
    
    suspend fun setCurrentPresetId(presetId: String) {
        dataStore.edit { preferences ->
            preferences[CURRENT_PRESET_ID] = presetId
        }
    }
    
    suspend fun setPlaybackSpeed(speed: Float) {
        dataStore.edit { preferences ->
            preferences[PLAYBACK_SPEED] = speed
        }
    }
    
    suspend fun setRepeatMode(mode: Int) {
        dataStore.edit { preferences ->
            preferences[REPEAT_MODE] = mode
        }
    }
    
    suspend fun setShuffleEnabled(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[SHUFFLE_ENABLED] = enabled
        }
    }
    
    suspend fun setDownloadOverWifiOnly(wifiOnly: Boolean) {
        dataStore.edit { preferences ->
            preferences[DOWNLOAD_OVER_WIFI_ONLY] = wifiOnly
        }
    }
}
