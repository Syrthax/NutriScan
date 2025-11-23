# 🚀 Quick Start Guide - NutriScan

## ⚡ Quick Setup (5 minutes)

### Prerequisites
- ✅ Android Studio Hedgehog (2023.1.1) or later
- ✅ JDK 17
- ✅ Android device or emulator (API 26+)

### Steps

1. **Open the Project**
   ```
   - Launch Android Studio
   - Click "Open"
   - Navigate to: nutriscan/app/android
   - Click "OK"
   ```

2. **Wait for Gradle Sync**
   - Android Studio will automatically download dependencies
   - This may take 2-5 minutes on first build
   - Wait for "BUILD SUCCESSFUL" message

3. **Run the App**
   - Connect Android device via USB (with USB debugging enabled)
   - OR start an Android emulator
   - Click the green "Run" button (▶️)
   - OR press `Shift + F10`

4. **Grant Camera Permission**
   - When app opens, tap "Scan Food"
   - Tap "Grant Permission" when prompted
   - Point camera at a food barcode to scan

## 📱 Testing the App

### Test with Sample Barcodes

Try these barcodes (or enter manually):

- **Coca-Cola**: `5449000000996`
- **Nutella**: `3017620422003`
- **Oreo**: `7622210449283`
- **KitKat**: `7613034626844`
- **Pringles**: `5053990101979`

### Manual Entry Method

If you don't have a physical product:

1. Tap "Scan Food"
2. Tap "Enter Barcode Manually"
3. Type one of the barcodes above
4. Tap "Search Product"

## 🔧 Troubleshooting

### Gradle Sync Failed
```bash
# In Android Studio terminal:
./gradlew clean
./gradlew build
```

### Camera Not Working
- Ensure device has a camera
- Check camera permission is granted
- Try on a real device (emulator cameras can be limited)

### API Returns "Product Not Found"
- Verify barcode is correct (13 digits)
- Try a different product
- Check internet connection

### Build Error: "SDK not found"
1. Go to: File → Project Structure → SDK Location
2. Set Android SDK location
3. Sync project again

## 📂 Project Structure Overview

```
src/main/java/com/sarthak/nutriscan/
├── data/           # API, Database, Repository
├── domain/         # Business models
├── presentation/   # UI Screens & ViewModels
├── navigation/     # Navigation setup
└── ui/theme/       # Colors, Typography, Theme
```

## 🎯 Key Files to Know

| File | Purpose |
|------|---------|
| `MainActivity.kt` | App entry point |
| `NutriScanApplication.kt` | Dependency injection |
| `HomeScreen.kt` | Main screen UI |
| `ScanScreen.kt` | Camera + ML Kit scanning |
| `ResultScreen.kt` | Product details display |
| `ProductRepository.kt` | Data operations |
| `OpenFoodFactsApi.kt` | API interface |

## 🧪 Development Tips

### Enable Debug Logging
API calls are logged in Debug builds. Check Logcat with filter: `OkHttp`

### View Database (Android Studio)
1. Run app on emulator
2. Tools → App Inspection → Database Inspector
3. Explore `scanned_items` table

### Modify Colors
Edit: `ui/theme/Color.kt`

### Change API Endpoint
Edit: `data/remote/OpenFoodFactsApi.kt`

## 🎨 Customization Points

### Theme Colors
```kotlin
// ui/theme/Color.kt
val PrimaryGreen = Color(0xFF4CAF50)  // Change main color
```

### API Timeout
```kotlin
// NutriScanApplication.kt
.connectTimeout(30, TimeUnit.SECONDS)  // Adjust timeout
```

### Database Name
```kotlin
// data/local/NutriScanDatabase.kt
"nutriscan_database"  // Change DB name
```

## 📞 Support

If you encounter issues:
1. Check README.md for detailed documentation
2. Verify all prerequisites are met
3. Clean and rebuild project
4. Check Android Studio's Build output for errors

## ✨ Next Steps

Once the app is running:

1. ⭐ Star some products
2. 📜 Check your scan history
3. 🎨 Explore the UI animations
4. 🔧 Customize the theme
5. 📝 Add new features

---

**Happy Coding! 🥗📱**
