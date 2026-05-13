# 📚 NallaNudi - Technical Dictionary

A modern Android application for learning technical and scientific terms in Kannada with English translations, explanations, and text-to-speech pronunciation.

**NallaNudi** means "Good Words" or "Good Terms" in Kannada - a comprehensive bilingual technical dictionary app designed to help users learn and master complex terminology across multiple subjects like Physics, Chemistry, Biology, and more.

---

## 🎯 Overview

NallaNudi is a feature-rich Android application that bridges the gap between English and Kannada technical terminology. Whether you're a student, professional, or language enthusiast, this app helps you learn, save, and practice technical words with detailed explanations and audio pronunciation.

### Why NallaNudi?
- **Bilingual Learning**: Learn technical terms in both English and Kannada
- **Audio Support**: Text-to-speech for both English and Kannada pronunciations
- **Comprehensive Database**: Extensive collection of technical terms across various subjects
- **Subject Organization**: Terms categorized by subject (Physics, Chemistry, Biology, etc.)
- **Save & Review**: Bookmark your favorite terms for quick access
- **Instant Search**: Fast search functionality across English and Kannada terms

---

## ✨ Key Features

### 1. **Smart Search**
   - Search technical terms in English or Kannada
   - Real-time search results as you type
   - Supports partial matching for flexible discovery

### 2. **Detailed Term Information**
   - English term with Kannada translation
   - Romanized Kannada pronunciation (phonetic spelling)
   - Comprehensive English explanation
   - Kannada explanation for deeper understanding
   - Subject/category classification

### 3. **Text-to-Speech (TTS)**
   - Hear English pronunciation of technical terms
   - Hear Kannada pronunciation for authentic learning
   - Audio explanations available
   - Perfect for auditory learners

### 4. **Save Favorites**
   - Bookmark important terms with heart icon
   - Create a personalized collection of learned terms
   - One-tap access to all saved words
   - Quick reference for revision

### 5. **Offline Access**
   - Complete functionality without internet
   - Local database with pre-loaded terms
   - No registration or login required

---

## 🏗️ Project Architecture

### Technology Stack

| Component | Technology |
|-----------|-----------|
| **Language** | Kotlin |
| **UI Framework** | Jetpack Compose |
| **Database** | Room (SQLite) |
| **Navigation** | Jetpack Navigation Compose |
| **Design System** | Material Design 3 |
| **Minimum SDK** | Android 7.0 (API 24) |
| **Target SDK** | Android 15 (API 35) |
| **Build Tool** | Gradle (Kotlin DSL) |
| **JVM Target** | Java 17 |

### Architecture Pattern: MVVM

The app follows the **Model-View-ViewModel (MVVM)** architecture pattern for clean code separation and maintainability:

```
┌─────────────────────────────────────────┐
│            UI Layer                      │
│  (Compose - MainScreen, SavedScreen)    │
├─────────────────────────────────────────┤
│            ViewModel Layer               │
│  (MainViewModel - manages UI state)     │
├─────────────────────────────────────────┤
│            Repository Layer              │
│  (TermRepository - data operations)     │
├─────────────────────────────────────────┤
│            Database Layer                │
│  (Room - AppDatabase, DAOs)             │
└─────────────────────────────────────────┘
```

---

## 📁 Project Structure

```
NallaNudi/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml          # App configuration & permissions
│   │   │   ├── java/com/example/nallanudi/
│   │   │   │   ├── MainActivity.kt          # Entry point & navigation setup
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/
│   │   │   │   │   │   ├── AppDatabase.kt   # Room database definition
│   │   │   │   │   │   ├── TermDao.kt       # Data Access Object for Terms
│   │   │   │   │   │   └── SavedWordDao.kt  # Data Access Object for Favorites
│   │   │   │   │   ├── models/
│   │   │   │   │   │   ├── Term.kt          # Term entity with all fields
│   │   │   │   │   │   └── SavedWord.kt     # SavedWord entity (favorites)
│   │   │   │   │   └── repository/
│   │   │   │   │       └── TermRepository.kt # Data layer business logic
│   │   │   │   ├── ui/
│   │   │   │   │   ├── MainScreen.kt        # Home screen UI
│   │   │   │   │   ├── SavedScreen.kt       # Saved words screen UI
│   │   │   │   │   └── theme/
│   │   │   │   │       └── Theme.kt         # Material 3 theme & colors
│   │   │   │   ├── viewmodel/
│   │   │   │   │   └── MainViewModel.kt     # Manages UI state & data flow
│   │   │   │   └── utils/
│   │   │   │       └── TTSHelper.kt         # Text-to-speech functionality
│   │   │   └── res/                         # Android resources
│   │   │       ├── values/                  # Strings, colors, dimensions
│   │   │       ├── mipmap/                  # App icons
│   │   │       └── drawable/                # Drawable resources
│   │   ├── androidTest/                     # UI tests
│   │   └── test/                            # Unit tests
│   ├── build.gradle.kts                     # App-level build configuration
│   └── proguard-rules.pro                   # ProGuard rules for release builds
│
├── gradle/
│   ├── libs.versions.toml                   # Centralized dependency management
│   └── wrapper/
│       └── gradle-wrapper.properties        # Gradle version
│
├── build.gradle.kts                         # Project-level build configuration
├── settings.gradle.kts                      # Project structure definition
├── gradle.properties                        # Gradle settings
├── gradlew & gradlew.bat                    # Gradle wrapper scripts
├── local.properties                         # Local machine configuration
└── README.md                                # Project documentation
```

### Core Components

#### **1. Data Models** (`Term.kt`, `SavedWord.kt`)
- **Term**: Represents a technical term with:
  - English word and Kannada translation
  - Romanized pronunciation
  - English and Kannada explanations
  - Subject/category
  
- **SavedWord**: Represents a saved/bookmarked term (references Term)

#### **2. Database Layer** (`AppDatabase.kt`, DAOs)
- Uses **Room** for SQLite database management
- Provides DAOs (Data Access Objects) for:
  - CRUD operations on Terms
  - Managing saved/favorite words
  - Search functionality

#### **3. Repository** (`TermRepository.kt`)
- Single source of truth for data
- Abstracts database operations
- Exposes data through Kotlin Flow for reactive updates
- Methods:
  - `getAllTerms()`: Fetch all terms
  - `searchTerms(query)`: Search terms
  - `saveWord()`: Add to favorites
  - `removeSavedWord()`: Remove from favorites
  - `getAllSavedWords()`: Fetch favorite terms
  - `isSaved()`: Check if term is saved

#### **4. ViewModel** (`MainViewModel.kt`)
- Manages UI state and logic
- Handles user interactions
- Manages database operations through repository
- Exposes data to UI through StateFlow/Flow

#### **5. UI Layer** (Jetpack Compose)
- **MainScreen**: Search and browse terms
- **SavedScreen**: View and manage saved words
- **Material 3 Design**: Modern, responsive UI

#### **6. Utilities** (`TTSHelper.kt`)
- Text-to-speech engine integration
- Handles audio pronunciation in English and Kannada
- Lifecycle management for TTS resources

---

## 🎨 UI/UX Features

### Main Screen
- **Header**: App title with saved words quick access
- **Search Bar**: Real-time search with clear icons
- **Term Cards**: Display term with:
  - English term (large, highlighted)
  - Kannada translation in Kannada script
  - Pronunciation button (▶)
  - Explanation button
  - Save/favorite heart icon (toggleable)
- **Term Details**: 
  - English explanation
  - Subject/category badge
  - Kannada explanation (faded for context)

### Saved Words Screen
- **Back Navigation**: Return to main screen
- **Saved Terms List**: All bookmarked terms
- **Delete Action**: Trash icon to remove from favorites
- **Persistent Storage**: All saved words persist across app sessions

---

## 📸 Screenshots

### Screen 1: Main Dictionary Screen
![Main Dictionary Screen](screenshot/IMG_20260513_100950.jpg)

The main screen displays technical terms with:
- Search functionality (English/Kannada)
- Term definitions and explanations
- Pronunciation buttons
- Subject categorization (Physics, Chemistry, etc.)
- Save/favorite feature (heart icon)
- Example shown: "Acceleration" and "Acid" terms

### Screen 2: Search Results
![Search Results](screenshot/IMG_20260513_101006.jpg)

Search results are displayed instantly:
- Term: "Gravity"
- Kannada: "ಗುರುತ್ವಾಕರ್ಷಣೆ" (Gurutvākarṣaṇe)
- Explanation: "Force that pulls objects toward the center of the earth"
- Subject: Physics
- Interactive pronunciation and explanation buttons

### Screen 3: Saved Words Collection
![Saved Words Screen](screenshot/Screenshot_2026-05-13-10-09-21-68_c5ea1357ab1113bb7480fc2e85f090d9.jpg)

Saved words screen showing:
- All bookmarked terms in one place
- Back navigation
- Quick access to frequently reviewed terms
- Delete functionality for each saved word
- Examples include: Acceleration, Acid, Algae, Compass, Corrosion, DNA, Diffraction, Gravity

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (2024.1 or later)
- JDK 17 or higher
- Android SDK with minimum API 24 (Android 7.0)
- Gradle 8.0+

### Installation Steps

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd NallaNudi
   ```

2. **Open in Android Studio**
   - File → Open → Select the NallaNudi folder
   - Android Studio will automatically sync Gradle

3. **Configure Build**
   - Update `local.properties` with your Android SDK path:
     ```properties
     sdk.dir=/path/to/android/sdk
     ```

4. **Build the Project**
   ```bash
   ./gradlew build        # Build the project
   ./gradlew assembleDebug # Build debug APK
   ```

5. **Run on Device/Emulator**
   - Connect Android device (with USB debugging enabled) or open emulator
   - Click Run in Android Studio or execute:
     ```bash
     ./gradlew installDebug
     ```

### Build Variants
- **Debug**: Full debugging capabilities, larger APK
- **Release**: Optimized with ProGuard, smaller APK

---

## 📋 Dependencies

### Core Android Libraries
```toml
androidx-core-ktx: 1.13.1
androidx-lifecycle-runtime-ktx: 2.8.1
androidx-activity-compose: 1.9.0
```

### Jetpack Compose
```toml
androidx-compose-bom: 2024.06.00
androidx-compose-ui: Latest
androidx-compose-material3: Latest
androidx-navigation-compose: Latest
```

### Database & Persistence
```toml
androidx-room: 2.6.1
androidx-room-ktx: 2.6.1
```

### Code Generation
```toml
google-devtools-ksp: 1.9.24
```

All versions are managed centrally in `gradle/libs.versions.toml`

---

## 🔄 App Flow

```
┌─────────────┐
│   Launch    │
└──────┬──────┘
       │
       ▼
┌──────────────────┐
│   MainActivity   │
│  Initialize DB   │
│  Setup TTS       │
└──────┬───────────┘
       │
       ▼
┌──────────────────────────┐
│   Navigation Setup       │
│  startDestination: Main  │
└──────┬───────────────────┘
       │
       ├─────────────────┐
       │                 │
       ▼                 ▼
┌──────────────┐    ┌──────────────┐
│  MainScreen  │    │ SavedScreen  │
│ - Search     │    │ - Favorites  │
│ - Browse     │    │ - Manage     │
│ - Save       │◄──►│ - Delete     │
└──────────────┘    └──────────────┘
```

---

## 💾 Data Management

### Database Schema

**Terms Table**
| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER PRIMARY KEY | Unique identifier |
| english_term | TEXT | English technical term |
| kannada_term | TEXT | Kannada translation |
| romanized | TEXT | Kannada pronunciation (Latin script) |
| english_explanation | TEXT | English definition |
| kannada_explanation | TEXT | Kannada definition |
| subject | TEXT | Subject/category |

**SavedWords Table**
| Column | Type | Description |
|--------|------|-------------|
| id | INTEGER PRIMARY KEY | Unique identifier |
| term_id | INTEGER FOREIGN KEY | Reference to Terms table |

### Offline-First Design
- All data is pre-loaded in the local database
- No network calls required
- Complete app functionality without internet
- Smooth, fast performance

---

## 🛠️ Building for Release

### Create Release APK
```bash
./gradlew assembleRelease
```

### Sign APK
1. Create keystore (if not exists):
   ```bash
   keytool -genkey -v -keystore release.keystore -keyalg RSA -keysize 2048 -validity 10000
   ```

2. Configure signing in `build.gradle.kts`:
   ```kotlin
   signingConfigs {
       release {
           storeFile = file("path/to/release.keystore")
           storePassword = "your-password"
           keyAlias = "key-alias"
           keyPassword = "key-password"
       }
   }
   ```

3. Build signed APK:
   ```bash
   ./gradlew assembleRelease
   ```

---

## 🧪 Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests (UI Tests)
```bash
./gradlew connectedAndroidTest
```

### Test Files Location
- Unit tests: `app/src/test/`
- UI tests: `app/src/androidTest/`

---

## 📝 Features in Detail

### Search Functionality
- **Real-time search**: Results update as you type
- **Bilingual search**: Search in English or Kannada
- **Case-insensitive**: Flexible matching
- **Partial matching**: Find terms even with incomplete input

### Text-to-Speech
- Native Android TTS engine integration
- English and Kannada pronunciation support
- Handles both term and explanation audio
- Graceful fallback if TTS unavailable

### Save/Favorites System
- One-tap bookmarking with heart icon
- Visual feedback (filled/unfilled heart)
- Persistent storage using Room database
- Quick access via Saved Words screen

### Subject Classification
- Terms organized by academic subjects
- Examples: Physics, Chemistry, Biology, Mathematics
- Easy filtering by category

---

## 🎓 Use Cases

1. **Student Learning**: Study technical terminology for exams
2. **Language Learning**: Master Kannada through familiar English terms
3. **Quick Reference**: Look up technical terms on the fly
4. **Pronunciation Practice**: Perfect English and Kannada pronunciation
5. **Knowledge Building**: Build vocabulary progressively through saved terms

---

## 🔮 Future Enhancements

- [ ] Quiz mode to test knowledge
- [ ] Flashcard system for spaced repetition
- [ ] Progress tracking and statistics
- [ ] Multiple language support (Hindi, Tamil, etc.)
- [ ] User-generated content/custom terms
- [ ] Voice search capability
- [ ] Export saved words to PDF/CSV
- [ ] Social sharing of favorite terms
- [ ] Advanced analytics on learning patterns
- [ ] Offline data synchronization

---

## 🐛 Known Limitations

- TTS quality depends on device's text-to-speech engine
- Large search queries might take slightly longer on older devices
- Database updates require app reinstall
- No cloud synchronization (offline-only)

---

## 📱 Device Requirements

- **Minimum Android Version**: Android 7.0 (API 24)
- **Target Android Version**: Android 15 (API 35)
- **Recommended RAM**: 2GB+
- **Storage**: ~5-10MB for APK + database
- **Screen Sizes**: Optimized for all phone sizes (6-8 inches)

---

## 🔒 Permissions

The app requires the following permissions (defined in `AndroidManifest.xml`):
- None critical - the app operates entirely locally with no network access
- Optional: Microphone (if implementing voice search in future)

---

## 👨‍💻 Development Notes

### Code Style
- Follows Kotlin conventions and best practices
- Uses modern coroutines for async operations
- MVVM pattern for clean architecture
- Jetpack Compose for declarative UI

### Key Decisions
1. **Room Database**: Chosen for offline capability and type safety
2. **Jetpack Compose**: Modern UI framework for reactive UI
3. **Material 3**: Current Material Design standard
4. **Kotlin Flow**: For reactive data streams

### Performance Considerations
- Database queries are optimized with proper indexing
- UI updates are reactive (no blocking operations)
- Memory-efficient TTS resource management
- Lazy loading of search results

---

## 📞 Support & Feedback

For issues, feature requests, or feedback:
- Open an issue on GitHub
- Check existing issues before creating new ones
- Provide detailed reproduction steps for bugs

---

## 📄 License

This project is part of a resume portfolio project. Please check the LICENSE file for detailed terms.

---

## 👤 Author

**Created by: Mohsin Zafar  
**Project:** NallaNudi - Technical Dictionary  
**Last Updated:** May 13, 2026



---

## 🙏 Acknowledgments

- Material Design team for Material 3 specifications
- Android team for Jetpack libraries
- Kannada language community for terminology
- Beta testers and early users for valuable feedback

---

## 📚 Additional Resources

- [Android Developer Documentation](https://developer.android.com/)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose)
- [Room Database Guide](https://developer.android.com/jetpack/androidx/releases/room)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
- [Material Design 3](https://m3.material.io/)

---

**Thank you for using NallaNudi! Happy learning! 📚✨**
