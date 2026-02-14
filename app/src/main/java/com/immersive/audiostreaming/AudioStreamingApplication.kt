package com.immersive.audiostreaming

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for Hilt dependency injection.
 * This is the entry point for the app.
 */
@HiltAndroidApp
class AudioStreamingApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize any app-wide components here
        // e.g., Timber for logging, LeakCanary for memory leak detection, etc.
    }
}
