# Immersive Audio Streaming App

A production-ready Android audio streaming application built with Clean Architecture and MVVM pattern.

## 📱 Features

- **HLS Audio Streaming** - Stream high-quality audio from remote servers
- **Background Playback** - Continue listening with the app minimized using MediaSession API
- **5-Band Equalizer** - Fine-tune audio with frequency bands (60Hz, 230Hz, 910Hz, 3.6kHz, 14kHz)
- **Bass Boost** - Enhance low-frequency sounds with adjustable bass boost
- **Audio Presets** - Quick access to Cinema, Music, Podcast, and Flat presets
- **Custom Waveform Visualizer** - Animated audio visualization using Canvas
- **Offline Playback** - Download tracks for offline listening
- **Lock Screen Controls** - Full media controls on lock screen and notifications
- **Material 3 UI** - Modern, beautiful interface with dark mode support

## 🏗️ Architecture

This project follows **Clean Architecture** principles with clear separation of concerns:

```
├── Data Layer
│   ├── Local (Room Database, DataStore)
│   ├── Remote (Retrofit API)
│   └── Repository Implementations
│
├── Domain Layer
│   ├── Models
│   ├── Repository Interfaces
│   └── Use Cases
│
└── Presentation Layer
    ├── ViewModels (MVVM)
    ├── Compose UI Screens
    └── Theme & Components
```

## 🛠️ Tech Stack

- **Language:** Kotlin 100%
- **UI Framework:** Jetpack Compose with Material 3
- **Architecture:** Clean Architecture + MVVM
- **Dependency Injection:** Hilt
- **Audio Playback:** Media3 (ExoPlayer)
- **Background Service:** MediaSessionService
- **Database:** Room
- **Networking:** Retrofit + OkHttp
- **Preferences:** DataStore
- **Async:** Coroutines + Flow
- **Image Loading:** Coil
- **Testing:** JUnit, MockK, Turbine, Compose Testing

## � Project Structure

```
app/src/main/java/com/immersive/audiostreaming/
├── data/
│   ├── local/
│   │   ├── database/        # Room entities, DAOs, Database
│   │   └── datastore/       # Preferences management
│   ├── remote/
│   │   ├── api/             # Retrofit API service
│   │   └── dto/             # API response models
│   └── repository/          # Repository implementations
│
├── domain/
│   ├── model/               # Domain models
│   ├── repository/          # Repository interfaces
│   └── usecase/             # Business logic
│
├── presentation/
│   ├── player/              # Player screen & ViewModel
│   ├── equalizer/           # Equalizer screen & ViewModel
│   ├── components/          # Reusable UI components
│   └── theme/               # Material 3 theme
│
├── service/
│   └── playback/            # MediaSession service & audio effects
│
└── di/                      # Hilt dependency injection modules
```

## 🚀 Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34
- Gradle 8.0+

### Installation

1. Clone the repository
```bash
git clone  https://github.com/Nikanwar3/Immersive-Audio-Streaming-App.git
cd immersive-audio-streaming-app
```

2. Open the project in Android Studio

3. Sync Gradle dependencies
```bash
./gradlew build
```

4. **(Optional)** Update the API endpoint in `app/src/main/java/com/immersive/audiostreaming/di/AppModule.kt`:
```kotlin
```
> **Note:** This is a demonstration project. The API endpoint is a placeholder. To test the app, you can:
> - Use a mock API service like [JSONPlaceholder](https://jsonplaceholder.typicode.com/) or [MockAPI](https://mockapi.io/)
> - Create your own backend API
> - Use local audio files for testing

5. Run the app on an emulator or physical device

## 🧪 Testing

Run unit tests:
```bash
./gradlew test
```

Run instrumented tests:
```bash
./gradlew connectedAndroidTest
```


## � Key Highlights

- ✅ **Production-Ready Code** - No shortcuts, proper error handling, lifecycle management
- ✅ **Clean Architecture** - Proper separation of Data, Domain, and Presentation layers
- ✅ **Reactive Programming** - StateFlow for reactive UI updates
- ✅ **Comprehensive Testing** - Unit tests for ViewModels and use cases, UI tests for screens
- ✅ **Modern Android** - Latest Jetpack libraries and best practices
- ✅ **Performance Optimized** - ProGuard configuration, efficient caching, optimized queries

## 📄 License

This project is available for educational and portfolio purposes.

## 👤 Author

**Your Name**
- GitHub: [@Nikanwar3](https://github.com/Nikanwar3)


## 🙏 Acknowledgments

Built with modern Android development best practices and latest Jetpack libraries.

---

⭐ If you found this project helpful, please give it a star!
