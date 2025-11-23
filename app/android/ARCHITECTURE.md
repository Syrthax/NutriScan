# 🏗️ NutriScan Architecture

## Architecture Overview

NutriScan follows **Clean Architecture** principles with **MVVM** pattern for presentation layer.

## Layer Structure

```
┌─────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                    │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │   Screens    │  │  ViewModels  │  │  Components  │  │
│  │  (Compose)   │←→│  (StateFlow) │  │   (Reusable) │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                     DOMAIN LAYER                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │   Product    │  │  NutriScore  │  │  Nutriments  │  │
│  │   (Model)    │  │    (Enum)    │  │   (Model)    │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
└─────────────────────────────────────────────────────────┘
                          ↓
┌─────────────────────────────────────────────────────────┐
│                      DATA LAYER                          │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │
│  │  Repository  │  │    Mapper    │  │  Remote DTO  │  │
│  │              │  │ (DTO→Domain) │  │   (Moshi)    │  │
│  └──────────────┘  └──────────────┘  └──────────────┘  │
│         ↓                                    ↓           │
│  ┌──────────────┐                   ┌──────────────┐   │
│  │  Local (DB)  │                   │ Remote (API) │   │
│  │    Room      │                   │   Retrofit   │   │
│  └──────────────┘                   └──────────────┘   │
└─────────────────────────────────────────────────────────┘
```

## Data Flow

### Scanning Flow
```
User Action (Scan)
    ↓
ScanScreen (CameraX + ML Kit)
    ↓
Barcode Detected
    ↓
Navigate to ResultScreen
    ↓
ResultViewModel.loadProduct(barcode)
    ↓
ProductRepository.getProduct(barcode)
    ↓
OpenFoodFactsApi (Retrofit)
    ↓
ProductDto (from API)
    ↓
Mapper.toDomain()
    ↓
Product (Domain Model)
    ↓
Save to Room Database (History)
    ↓
Update UI State (StateFlow)
    ↓
ResultScreen renders Product
```

### History/Starred Flow
```
User Opens History/Starred
    ↓
HistoryViewModel / StarredViewModel
    ↓
Repository.getHistory() / getStarredItems()
    ↓
Room DAO Query (Flow)
    ↓
Flow<List<ScannedItemEntity>>
    ↓
StateFlow in ViewModel
    ↓
Screen collects State
    ↓
LazyColumn renders items
```

## Component Dependencies

### MainActivity
```kotlin
MainActivity
  ↓
  ├─ NutriScanTheme
  ├─ NavController
  └─ NutriScanNavigation
      ↓
      ├─ HomeScreen
      ├─ ScanScreen
      ├─ ResultScreen (+ ResultViewModel)
      ├─ HistoryScreen (+ HistoryViewModel)
      └─ StarredScreen (+ StarredViewModel)
```

### Dependency Injection (Manual)
```kotlin
NutriScanApplication
  ↓
  ├─ NutriScanDatabase
  │   └─ ScannedItemDao
  ├─ Retrofit
  │   ├─ OkHttpClient
  │   └─ OpenFoodFactsApi
  └─ ProductRepository
      ├─ OpenFoodFactsApi
      └─ ScannedItemDao
```

### ViewModel Dependencies
```kotlin
ResultViewModel(repository: ProductRepository)
HistoryViewModel(repository: ProductRepository)
StarredViewModel(repository: ProductRepository)
```

## Screen Architecture

### Home Screen
```
HomeScreen
  ├─ No ViewModel needed (simple navigation)
  ├─ Buttons → Navigate
  └─ About Modal → Opens URLs
```

### Scan Screen
```
ScanScreen
  ├─ ScanViewModel (barcode state)
  ├─ CameraX (camera preview)
  ├─ ML Kit (barcode detection)
  ├─ Permission handling
  └─ Manual entry fallback
```

### Result Screen
```
ResultScreen
  ├─ ResultViewModel
  │   ├─ loadProduct(barcode)
  │   └─ toggleStar(barcode)
  ├─ ProductUiState (Loading/Success/Error)
  ├─ Product details UI
  └─ Star button
```

### History Screen
```
HistoryScreen
  ├─ HistoryViewModel
  │   └─ Flow<List<ScannedItemEntity>>
  ├─ LazyColumn (list)
  └─ Delete functionality
```

### Starred Screen
```
StarredScreen
  ├─ StarredViewModel
  │   └─ Flow<List<ScannedItemEntity>>
  ├─ LazyColumn (list)
  └─ Remove star functionality
```

## State Management

### UI State Pattern
```kotlin
sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(
        val product: Product,
        val isStarred: Boolean
    ) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}
```

### StateFlow Usage
```kotlin
// ViewModel
private val _uiState = MutableStateFlow<ProductUiState>(Loading)
val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

// Screen
val state by viewModel.uiState.collectAsState()
when (state) {
    Loading -> LoadingView()
    Success -> ProductContent()
    Error -> ErrorView()
}
```

### Room Flow
```kotlin
// DAO
@Query("SELECT * FROM scanned_items ORDER BY timestamp DESC")
fun getAllItems(): Flow<List<ScannedItemEntity>>

// ViewModel
val historyItems: StateFlow<List<ScannedItemEntity>> = 
    repository.getHistory()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
```

## Navigation Architecture

### Route Definitions
```kotlin
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Scan : Screen("scan")
    object Result : Screen("result/{barcode}") {
        fun createRoute(barcode: String) = "result/$barcode"
    }
    object History : Screen("history")
    object Starred : Screen("starred")
}
```

### Navigation Flow
```
Home (start destination)
  ↓
  ├─ Scan → Result/{barcode}
  ├─ History → Result/{barcode}
  └─ Starred → Result/{barcode}
```

## Threading Model

### Coroutines Usage
```
Main Thread (UI)
  ↓
ViewModel (viewModelScope)
  ↓
Repository (suspend functions)
  ↓
  ├─ Room (IO dispatcher - automatic)
  └─ Retrofit (IO dispatcher - automatic)
```

### Dispatcher Strategy
```kotlin
// Room - handled internally
@Dao
interface ScannedItemDao {
    @Query("...")
    fun getAllItems(): Flow<List<ScannedItemEntity>>
    // Flow collection happens on Main by default
}

// Retrofit - handled internally
interface OpenFoodFactsApi {
    @GET("...")
    suspend fun getProduct(barcode: String): Response<ProductResponse>
    // Automatically switches to IO dispatcher
}

// ViewModel
viewModelScope.launch {
    // Runs on Main
    val result = repository.getProduct(barcode)
    // Repository handles thread switching
}
```

## Error Handling Strategy

```
API Call
  ↓
Try-Catch in Repository
  ↓
Result<Product> returned
  ↓
ViewModel processes Result
  ↓
  ├─ Success → Update UI state
  └─ Failure → Show error message
```

## Memory Management

### ViewModel Lifecycle
- Survives configuration changes
- Cleared when back stack entry removed
- Uses viewModelScope for cancellation

### Flow Lifecycle
- SharingStarted.WhileSubscribed(5000)
- Stops collection 5 seconds after last subscriber
- Restarts when resubscribed

### Image Loading (Coil)
- Automatic caching
- Memory and disk cache
- Lifecycle-aware

## Security Considerations

1. **API Keys**: Not needed (public API)
2. **ProGuard**: Enabled for release builds
3. **Network Security**: HTTPS enforced
4. **Data Storage**: Room database (encrypted on device)
5. **Permissions**: Runtime permission handling

## Testing Architecture

```
Unit Tests
  ├─ ViewModels (with test dispatcher)
  ├─ Repository (with mock API/DAO)
  └─ Mappers

Integration Tests
  ├─ Room Database
  └─ API integration

UI Tests
  ├─ Compose UI tests
  └─ Navigation tests
```

## Performance Optimizations

1. **Lazy Loading**: LazyColumn for lists
2. **Image Caching**: Coil automatic caching
3. **Database Indexing**: Primary key on barcode
4. **Network Caching**: OkHttp cache
5. **Flow debouncing**: 5-second timeout
6. **Compose recomposition**: Remember & keys

## Scalability Considerations

### Future Enhancements
- Dependency Injection (Hilt)
- Offline-first with sync
- Background sync workers
- Pagination for large lists
- Multi-module architecture
- Feature modules

---

**Architecture Pattern**: Clean Architecture + MVVM  
**UI Framework**: Jetpack Compose  
**Language**: Kotlin  
**Min SDK**: 26 (Android 8.0)  
**Target SDK**: 34 (Android 14)
