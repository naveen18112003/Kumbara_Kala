<p align="center">
  <img src="docs/banner.png" alt="Kumbara-Kala Banner" width="100%" />
</p>

<h1 align="center">🏺 Kumbara-Kala</h1>

<p align="center">
  <strong>AI-Powered Benefit Story Card Generator for Traditional Clay Artisans</strong>
</p>

<p align="center">
  <a href="#features">Features</a> •
  <a href="#architecture">Architecture</a> •
  <a href="#tech-stack">Tech Stack</a> •
  <a href="#getting-started">Getting Started</a> •
  <a href="#screenshots">Screenshots</a> •
  <a href="#localization">Localization</a> •
  <a href="#license">License</a>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Platform" />
  <img src="https://img.shields.io/badge/Language-Kotlin-purple?logo=kotlin" alt="Language" />
  <img src="https://img.shields.io/badge/UI-Jetpack%20Compose-blue?logo=jetpackcompose" alt="UI" />
  <img src="https://img.shields.io/badge/AI-Gemini%202.5%20Flash-orange?logo=google" alt="AI" />
  <img src="https://img.shields.io/badge/Min%20SDK-24-brightgreen" alt="Min SDK" />
  <img src="https://img.shields.io/badge/Target%20SDK-35-brightgreen" alt="Target SDK" />
  <img src="https://img.shields.io/badge/Architecture-MVVM%20Clean-informational" alt="Architecture" />
  <img src="https://img.shields.io/badge/License-MIT-yellow" alt="License" />
</p>

---

## 📖 Overview

**Kumbara-Kala** (ಕುಂಬಾರ-ಕಲಾ — *"Potter's Art"* in Kannada) is an Android application designed to empower traditional clay artisans in rural Karnataka by digitizing their marketing efforts. The app leverages **Google's Gemini 2.5 Flash AI** to generate compelling benefit descriptions for handcrafted clay products and produces beautiful, shareable **Benefit Story Cards** — ready for WhatsApp and social media.

### 🎯 Problem Statement

Traditional clay artisans (Kumbāras) lack digital literacy and marketing tools to compete in the modern marketplace. They produce beautiful, eco-friendly products but struggle to communicate the health, environmental, and cultural benefits of their craft to potential customers.

### 💡 Solution

Kumbara-Kala provides a simple, intuitive interface (with **Kannada language support**) that:
1. Lets artisans photograph their clay products
2. Uses AI to generate culturally-relevant benefit descriptions
3. Creates professional marketing cards with a single tap
4. Shares directly to WhatsApp — the primary communication tool in rural India

---

## ✨ Features

### Core Functionality
| Feature | Description |
|---------|-------------|
| 📸 **Product Catalogue** | Photograph and organize clay products by category (Pots, Lamps, Utensils, Décor, Idols, Tiles) |
| 🤖 **AI Benefit Generation** | Gemini 2.5 Flash generates culturally-aware benefit text in English & Kannada |
| 🎨 **Story Card Creator** | Canvas-rendered 1080×1080 marketing cards with 5 template styles |
| ✏️ **Card Editor** | Customize text, font size, template, and layout before export |
| 📤 **WhatsApp Sharing** | One-tap share with formatted captions via FileProvider |
| 📊 **Analytics Dashboard** | Track products added, cards created, and shares completed |
| ⚙️ **Settings** | Language toggle, export quality, API key management, cache control |

### Technical Highlights
| Feature | Implementation |
|---------|---------------|
| 🔒 **Offline-First** | 12 fallback benefit templates per category — works without internet |
| 🌐 **Bilingual** | Full English + Kannada (ಕನ್ನಡ) localization with runtime switching |
| 📱 **Low-End Device Optimized** | EXIF-aware image compression, sample-size decoding, memory management |
| 🏗️ **Clean Architecture** | Strict MVVM with Domain/Data/Presentation separation |
| 💉 **Dependency Injection** | Hilt for compile-time DI across all layers |
| 💾 **Local Persistence** | Room database + DataStore for structured and preference data |
| 🔐 **Security** | No PII uploaded, FileProvider for URI safety, input sanitization |

---

## 🏗️ Architecture

The app follows **Clean Architecture** with **MVVM** pattern:

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION                         │
│  ┌──────────┐  ┌──────────┐  ┌────────────────────┐    │
│  │ Screens  │→ │ViewModels│→ │  UI Components     │    │
│  │ (Compose)│  │  (Hilt)  │  │ (Buttons,Shimmer..)│    │
│  └──────────┘  └──────────┘  └────────────────────┘    │
├─────────────────────────────────────────────────────────┤
│                      DOMAIN                             │
│  ┌──────────────────┐  ┌───────────────────────────┐   │
│  │   Models (6)     │  │ Repository Interfaces (5) │   │
│  │ Product,Artisan, │  │ Artisan,Product,StoryCard  │   │
│  │ StoryCard,etc.   │  │ Analytics,AiBenefit        │   │
│  └──────────────────┘  └───────────────────────────┘   │
├─────────────────────────────────────────────────────────┤
│                       DATA                              │
│  ┌────────┐ ┌─────────┐ ┌──────────┐ ┌────────────┐   │
│  │  Room  │ │ Retrofit│ │DataStore │ │FileStorage │   │
│  │  (DB)  │ │(Gemini) │ │ (Prefs)  │ │ (Images)   │   │
│  └────────┘ └─────────┘ └──────────┘ └────────────┘   │
│  ┌─────────────────────────────────────────────────┐   │
│  │          Repository Implementations (5)          │   │
│  └─────────────────────────────────────────────────┘   │
├─────────────────────────────────────────────────────────┤
│                  DEPENDENCY INJECTION                   │
│     AppModule │ DatabaseModule │ NetworkModule │ Repo   │
└─────────────────────────────────────────────────────────┘
```

### Navigation Flow

```
Splash → Language Selection → Onboarding → Home Dashboard
                                              ├── Catalogue → Add/Edit Product
                                              ├── Benefit Generator → Card Preview → Card Editor
                                              ├── Saved Cards
                                              ├── Analytics
                                              └── Settings
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| **Language** | Kotlin 2.1.0 |
| **UI Framework** | Jetpack Compose + Material 3 |
| **Architecture** | MVVM + Clean Architecture |
| **DI** | Hilt (Dagger) 2.53.1 |
| **Database** | Room 2.6.1 |
| **Networking** | Retrofit 2.11 + OkHttp 4.12 |
| **Serialization** | Moshi 1.15.1 |
| **Image Loading** | Coil 2.7.0 |
| **Preferences** | DataStore 1.1.1 |
| **AI Engine** | Google Gemini 2.5 Flash |
| **Navigation** | Navigation Compose 2.8.5 |
| **Background Work** | WorkManager 2.10.0 |
| **Typography** | Google Fonts (Playfair Display + Inter) |
| **Build** | AGP 8.7.3 + KSP |
| **Min SDK** | 24 (Android 7.0) |
| **Target SDK** | 35 (Android 15) |

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio** Ladybug (2024.2.1) or later
- **JDK 17**
- **Android SDK** with API 35 installed
- **Google Gemini API Key** ([Get one here](https://aistudio.google.com/apikey))

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/keshripritesh/Kumbara-Kala.git
   cd Kumbara-Kala
   ```

2. **Add your Gemini API key**

   Open `app/build.gradle.kts` and replace:
   ```kotlin
   buildConfigField("String", "GEMINI_API_KEY", "\"YOUR_GEMINI_API_KEY_HERE\"")
   ```
   with your actual key:
   ```kotlin
   buildConfigField("String", "GEMINI_API_KEY", "\"AIzaSy...your_key...\"")
   ```

   > **Alternatively**, you can enter the API key at runtime in **Settings → API Configuration** within the app.

3. **Open in Android Studio**
   - File → Open → Select the project root
   - Wait for Gradle sync to complete

4. **Build and Run**
   ```bash
   ./gradlew assembleDebug
   ```
   Or press ▶️ in Android Studio.

### Build Variants

| Variant | Application ID | Description |
|---------|---------------|-------------|
| `debug` | `com.kumbara.kala.debug` | Development build with logging |
| `release` | `com.kumbara.kala` | Minified, shrunk, optimized for distribution |

---

## 📁 Project Structure

```
app/src/main/
├── java/com/kumbara/kala/
│   ├── KumbaraKalaApp.kt              # @HiltAndroidApp
│   ├── MainActivity.kt                # Single Activity (Compose)
│   │
│   ├── data/                           # DATA LAYER
│   │   ├── local/
│   │   │   ├── dao/                    # Room DAOs (4)
│   │   │   ├── database/              # KumbaraDatabase + TypeConverters
│   │   │   ├── datastore/             # PreferencesManager (DataStore)
│   │   │   ├── entity/                # Room Entities (4)
│   │   │   └── storage/               # FileStorageManager (Scoped Storage)
│   │   ├── remote/
│   │   │   └── api/                   # GeminiApiService + DTOs
│   │   └── repository/                # Repository Implementations (5)
│   │
│   ├── di/                             # HILT MODULES
│   │   ├── AppModule.kt
│   │   ├── DatabaseModule.kt
│   │   ├── NetworkModule.kt
│   │   └── RepositoryModule.kt
│   │
│   ├── domain/                         # DOMAIN LAYER
│   │   ├── model/                      # Domain Models (6)
│   │   └── repository/                # Repository Interfaces (5)
│   │
│   ├── ui/                             # PRESENTATION LAYER
│   │   ├── components/                 # Reusable Compose Components
│   │   ├── navigation/                # NavGraph + Screen routes
│   │   ├── screen/                    # 12 Feature Screens + ViewModels
│   │   │   ├── splash/
│   │   │   ├── language/
│   │   │   ├── onboarding/
│   │   │   ├── home/
│   │   │   ├── catalogue/
│   │   │   ├── product/
│   │   │   ├── benefit/
│   │   │   ├── card/
│   │   │   ├── savedcards/
│   │   │   ├── settings/
│   │   │   └── analytics/
│   │   └── theme/                     # Color, Type, Shape, Theme
│   │
│   └── util/                           # UTILITIES
│       ├── StoryCardRenderer.kt       # Canvas-based card generation
│       ├── ImageCompressor.kt         # EXIF correction + compression
│       ├── FallbackBenefits.kt        # Offline benefit templates
│       ├── ShareUtils.kt             # WhatsApp + generic sharing
│       ├── NetworkMonitor.kt         # Connectivity observer
│       ├── LocaleHelper.kt           # Runtime language switching
│       ├── Constants.kt              # App-wide constants
│       └── Extensions.kt             # Kotlin extensions
│
├── res/
│   ├── values/strings.xml             # English (80+ strings)
│   ├── values-kn/strings.xml          # Kannada translations
│   ├── drawable/                       # Vector icons (launcher)
│   ├── xml/                           # FileProvider, backup rules, locale config
│   └── ...
│
├── assets/
│   └── privacy_policy.html            # Bundled privacy policy
│
└── test/                               # Unit Tests
    └── java/com/kumbara/kala/
        ├── ui/screen/onboarding/       # OnboardingViewModelTest
        ├── domain/model/               # ProductCategoryTest
        └── util/                       # FallbackBenefitsTest, ExtensionsTest
```

**Total: 93 Kotlin source files | 12 screens | 9 ViewModels | 4 Hilt modules**

---

## 🌍 Localization

The app fully supports **two languages**:

| Language | Code | Coverage |
|----------|------|----------|
| 🇬🇧 English | `en` | 100% (80+ strings) |
| 🇮🇳 Kannada (ಕನ್ನಡ) | `kn` | 100% (80+ strings) |

Language can be switched:
- At first launch (Language Selection screen)
- Anytime from Settings
- Uses Android's per-app language API (API 33+) with fallback for older versions

---

## 🔌 API Integration

### Gemini 2.5 Flash

The app uses Google's Gemini 2.5 Flash model for generating culturally-aware benefit descriptions:

```
Artisan uploads photo → App sends category + product details → 
Gemini generates benefit text (EN + KN) → App renders story card
```

**Offline Fallback**: When no internet is available, the app uses a curated library of **12 benefit templates per category** covering health, environmental, cultural, and practical benefits — each with Kannada translations.

### Rate Limiting & Error Handling
- Automatic retry with exponential backoff
- Graceful degradation to fallback templates
- User-visible error states with retry actions
- Request timeout: 30 seconds

---

## 🧪 Testing

```bash
# Run unit tests
./gradlew testDebugUnitTest

# Run instrumented tests
./gradlew connectedDebugAndroidTest
```

### Test Coverage

| Suite | Tests | Covers |
|-------|-------|--------|
| `OnboardingViewModelTest` | 7 | Form validation, profile saving, edge cases |
| `FallbackBenefitsTest` | 5 | Category coverage, Kannada translations |
| `ProductCategoryTest` | 6 | String matching, enum lookup, i18n |
| `ExtensionsTest` | 4 | Date formatting, file size, string ops |

---

## 🎨 Design System

The app uses a **terracotta-inspired** design language:

| Token | Value | Usage |
|-------|-------|-------|
| Primary | `#C67B4B` | Buttons, active states |
| Primary Dark | `#8B4722` | Status bar, accents |
| Secondary | `#D4906A` | Secondary actions |
| Background | `#FFF8F0` | Main background |
| Surface | `#FFFAF5` | Cards, dialogs |
| Earth Cream | `#FFF3E0` | Subtle backgrounds |

**Typography**: Playfair Display (headings) + Inter (body) via Google Fonts downloadable fonts.

---

## 📋 Product Categories

| Category | English | Kannada | Icon |
|----------|---------|---------|------|
| POTS | Pots | ಮಡಕೆಗಳು | 🏺 |
| LAMPS | Lamps | ದೀಪಗಳು | 🪔 |
| UTENSILS | Utensils | ಪಾತ್ರೆಗಳು | 🍶 |
| DECOR | Décor | ಅಲಂಕಾರ | 🎭 |
| IDOLS | Idols | ಮೂರ್ತಿಗಳು | 🪷 |
| TILES | Tiles | ಹೆಂಚುಗಳು | 🧱 |
| OTHERS | Others | ಇತರೆ | 📦 |

---

## 🔒 Security & Privacy

- **No PII transmitted** — AI requests contain only product category and description
- **FileProvider** for all inter-app file sharing (no `file://` URIs)
- **Scoped Storage** compliant (API 29+)
- **Encrypted DataStore** for API key storage
- **Input sanitization** on all AI-generated content before rendering
- **Bundled privacy policy** accessible from Settings

---

## 📦 Release Build

```bash
# Create release APK (requires signing config)
./gradlew assembleRelease

# Create release AAB for Play Store
./gradlew bundleRelease
```

Configure signing in `app/build.gradle.kts`:
```kotlin
signingConfigs {
    create("release") {
        storeFile = file("keystore.jks")
        storePassword = System.getenv("STORE_PASSWORD")
        keyAlias = System.getenv("KEY_ALIAS")
        keyPassword = System.getenv("KEY_PASSWORD")
    }
}
```

---

## 🗺️ Roadmap

- [ ] 📷 Camera integration (direct capture)
- [ ] 🔊 Voice input for product descriptions (Kannada STT)
- [ ] 📱 QR code on story cards linking to artisan profile
- [ ] 🌐 Remote template updates without app update
- [ ] 📈 Firebase Analytics integration
- [ ] 🧪 Comprehensive UI testing suite (Compose Test Rule)
- [ ] 🏪 Google Play Store listing
- [ ] 👥 Multi-artisan support
- [ ] 🎯 Regional expansion (Tamil, Telugu, Hindi)

---

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

### Code Style
- Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use `ktlint` for formatting
- Write unit tests for new ViewModels and utility functions
- Document public APIs with KDoc

---

## 📄 License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Naveen Kumar Yadav**

- GitHub: [@https://github.com/naveen18112003](https://github.com/keshripritesh)

---

## 🙏 Acknowledgments

- **Karnataka's Kumbāra artisan community** — the inspiration behind this project
- **Google Gemini AI** — for powering intelligent benefit generation
- **Jetpack Compose** — for the modern, declarative UI framework
- **Material 3** — for the beautiful design system

---

<p align="center">
  Made with ❤️ for India's traditional artisans
</p>
<p align="center">
  <strong>ಕುಂಬಾರ-ಕಲಾ • कुम्हार-कला • Potter's Art</strong>
</p>
