package com.immersive.audiostreaming.di

import android.content.Context
import androidx.room.Room
import com.immersive.audiostreaming.data.local.database.AudioDatabase
import com.immersive.audiostreaming.data.local.database.dao.AudioTrackDao
import com.immersive.audiostreaming.data.local.database.dao.EqualizerPresetDao
import com.immersive.audiostreaming.data.local.database.dao.PlaylistDao
import com.immersive.audiostreaming.data.local.datastore.PreferencesManager
import com.immersive.audiostreaming.data.remote.api.AudioApiService
import com.immersive.audiostreaming.data.repository.AudioRepositoryImpl
import com.immersive.audiostreaming.data.repository.EqualizerRepositoryImpl
import com.immersive.audiostreaming.domain.repository.AudioRepository
import com.immersive.audiostreaming.domain.repository.EqualizerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

/**
 * Hilt module providing application-level dependencies.
 * Includes database, network, and repository dependencies.
 */
@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideAudioDatabase(
        @ApplicationContext context: Context
    ): AudioDatabase {
        return Room.databaseBuilder(
            context,
            AudioDatabase::class.java,
            AudioDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }
    
    @Provides
    @Singleton
    fun provideAudioTrackDao(database: AudioDatabase): AudioTrackDao {
        return database.audioTrackDao()
    }
    
    @Provides
    @Singleton
    fun providePlaylistDao(database: AudioDatabase): PlaylistDao {
        return database.playlistDao()
    }
    
    @Provides
    @Singleton
    fun provideEqualizerPresetDao(database: AudioDatabase): EqualizerPresetDao {
        return database.equalizerPresetDao()
    }
    
    @Provides
    @Singleton
    fun providePreferencesManager(
        @ApplicationContext context: Context
    ): PreferencesManager {
        return PreferencesManager(context)
    }
    
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        return OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    
    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://api.example.com/") // Replace with actual API URL
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    @Provides
    @Singleton
    fun provideAudioApiService(retrofit: Retrofit): AudioApiService {
        return retrofit.create(AudioApiService::class.java)
    }
    
    @Provides
    @Singleton
    fun provideAudioRepository(
        audioTrackDao: AudioTrackDao,
        playlistDao: PlaylistDao,
        apiService: AudioApiService
    ): AudioRepository {
        return AudioRepositoryImpl(audioTrackDao, playlistDao, apiService)
    }
    
    @Provides
    @Singleton
    fun provideEqualizerRepository(
        equalizerPresetDao: EqualizerPresetDao,
        preferencesManager: PreferencesManager
    ): EqualizerRepository {
        return EqualizerRepositoryImpl(equalizerPresetDao, preferencesManager)
    }
}
