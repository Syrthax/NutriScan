# 🥗 NutriScan - Food Nutrition Scanner

A modern Android app built with **Kotlin + Jetpack Compose** that helps users scan food barcodes and fetch nutritional information from the OpenFoodFacts API.

## ✨ Features

- 📷 **Barcode Scanning** with CameraX and ML Kit
- 🔍 **Manual Barcode Entry** option
- 📊 **Nutritional Information** display (calories, proteins, fats, sugars, etc.)
- ⭐ **Starred Items** - Bookmark your favorite products
- 📜 **Scan History** - Track all scanned items
- 🎨 **Premium UI** - Apple-style liquid-glass theme with smooth animations
- 🌿 **Green Theme** - Fresh, food-focused design

## 🏗️ Architecture

**Clean Architecture + MVVM Pattern**

```
app/
├── data/
│   ├── local/
│   │   ├── dao/          # Room DAOs
│   │   ├── entity/       # Room Entities
│   │   └── NutriScanDatabase.kt
│   ├── remote/
│   │   ├── dto/          # API Response models
│   │   └── OpenFoodFactsApi.kt
│   ├── mapper/           # DTO to Domain mappers
│   └── repository/       # Repository pattern
├── domain/
│   └── model/            # Domain models (Product, NutriScore, etc.)
├── presentation/
│   ├── home/             # Home Screen + ViewModel
│   ├── scan/             # Scan Screen + ViewModel
│   ├── result/           # Result Screen + ViewModel
│   ├── history/          # History Screen + ViewModel
│   ├── starred/          # Starred Screen + ViewModel
│   └── components/       # Reusable UI components
├── navigation/           # Navigation setup
├── ui/theme/             # App theme, colors, typography
├── NutriScanApplication.kt
└── MainActivity.kt
```

## 🛠️ Tech Stack

### Core
- **Kotlin** - Programming language
- **Jetpack Compose** - Modern UI toolkit
- **Material 3** - Design system

### Architecture Components
- **ViewModel** - State management
- **StateFlow** - Reactive streams
- **Navigation Compose** - Navigation

### Networking
- **Retrofit 2** - REST API client
- **Moshi** - JSON parser
- **OkHttp 3** - HTTP client

### Database
- **Room** - Local database
- **Coroutines** - Asynchronous programming

### Camera & Scanning
- **CameraX** - Camera API
- **ML Kit Barcode Scanning** - Barcode detection

### Image Loading
- **Coil** - Image loading library

### Permissions
- **Accompanist Permissions** - Permission handling

## 📱 Screens

### 1. Home Screen
- Premium gradient background
- Three main action buttons:
  - ⭐ Starred Items
  - 📜 Scan History
  - 📷 Scan Food
- Bottom info button (About modal)
- Links to portfolio and GitHub

### 2. Scan Screen
- Live camera preview
- ML Kit barcode detection
- Manual barcode entry option
- Permission handling

### 3. Result Screen
- Product image
- Product name & brand
- Nutri-Score badge (A-E rating)
- Detailed nutrition facts
- Ingredients list
- Star/unstar functionality

### 4. History Screen
- List of all scanned items
- Chronological order
- Swipe to delete
- Click to view details

### 5. Starred Screen
- List of bookmarked items
- Quick access to favorites
- Remove from starred

## 🎨 UI Features

- **Liquid Glass Cards** - Translucent, blurred backgrounds
- **Smooth Animations** - Spring-based animations
- **Premium Buttons** - Gradient backgrounds with bounce effects
- **Responsive Design** - Adapts to different screen sizes
- **Dark/Light Theme** - System theme support

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK API 26+ (Android 8.0+)

### Setup

1. **Clone the repository**
```bash
git clone https://github.com/Syrthax/NutriScan.git
cd NutriScan/app/android
```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the `android` folder
   - Wait for Gradle sync to complete

3. **Run the app**
   - Connect an Android device or start an emulator
   - Click "Run" (▶️) or press `Shift + F10`

### Build Variants
- **Debug** - Development build with logging
- **Release** - Production build with ProGuard

## 📦 Dependencies

See `app/build.gradle.kts` for complete list. Key dependencies:

```kotlin
// Jetpack Compose
implementation("androidx.compose:compose-bom:2024.02.00")
implementation("androidx.compose.material3:material3")
implementation("androidx.navigation:navigation-compose:2.7.7")

// Networking
implementation("com.squareup.retrofit2:retrofit:2.9.0")
implementation("com.squareup.retrofit2:converter-moshi:2.9.0")

// Room Database
implementation("androidx.room:room-runtime:2.6.1")
ksp("androidx.room:room-compiler:2.6.1")

// CameraX
implementation("androidx.camera:camera-camera2:1.3.1")

// ML Kit
implementation("com.google.mlkit:barcode-scanning:17.2.0")

// Image Loading
implementation("io.coil-kt:coil-compose:2.5.0")
```

## 🔑 Permissions

The app requires the following permissions:

```xml
<uses-permission android:name="android.permission.CAMERA" />
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## 🌐 API

Uses **OpenFoodFacts API**:
- Base URL: `https://world.openfoodfacts.org/`
- Endpoint: `/api/v0/product/{barcode}.json`
- No authentication required
- Free and open-source database

## 📄 License

This project is open source and available under the MIT License.

## 👨‍💻 Developer

**Sarthak Ghosh**
- Portfolio: [https://syrthax.github.io/](https://syrthax.github.io/)
- GitHub: [@Syrthax](https://github.com/Syrthax)

## 🙏 Acknowledgments

- [OpenFoodFacts](https://world.openfoodfacts.org/) - Food database
- [Material Design 3](https://m3.material.io/) - Design system
- [ML Kit](https://developers.google.com/ml-kit) - Barcode scanning

## 🐛 Known Issues

None at the moment. Please report issues on GitHub.

## 🔮 Future Enhancements

- [ ] Offline mode with cached data
- [ ] Product comparison feature
- [ ] Dietary preferences filters
- [ ] Allergen warnings
- [ ] Nutrition goals tracking
- [ ] Share product information
- [ ] Multiple language support

---

**Happy Scanning! 🥗📱**
