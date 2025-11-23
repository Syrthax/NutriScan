# 📡 NutriScan API Documentation

## OpenFoodFacts API Integration

### Base URL
```
https://world.openfoodfacts.org/
```

### Endpoint
```
GET /api/v0/product/{barcode}.json
```

## Request Details

### Method
`GET`

### Parameters
| Parameter | Type | Required | Description |
|-----------|------|----------|-------------|
| barcode | String | Yes | Product barcode (typically 13 digits EAN) |

### Example Request
```
GET https://world.openfoodfacts.org/api/v0/product/5449000000996.json
```

### Headers
```
Accept: application/json
```

## Response Structure

### Success Response (status: 1)

```json
{
  "status": 1,
  "product": {
    "product_name": "Coca-Cola",
    "brands": "Coca-Cola",
    "image_url": "https://images.openfoodfacts.org/...",
    "nutriscore_grade": "e",
    "code": "5449000000996",
    "nutriments": {
      "energy-kcal_100g": 42,
      "sugars_100g": 10.6,
      "fat_100g": 0,
      "proteins_100g": 0,
      "carbohydrates_100g": 10.6,
      "fiber_100g": 0,
      "salt_100g": 0.01
    },
    "ingredients_text": "Carbonated water, sugar, color..."
  }
}
```

### Product Not Found (status: 0)

```json
{
  "status": 0,
  "code": "1234567890123",
  "status_verbose": "product not found"
}
```

## Data Models

### ProductResponse
```kotlin
data class ProductResponse(
    val status: Int,           // 1 = found, 0 = not found
    val product: ProductDto?   // null if not found
)
```

### ProductDto
```kotlin
data class ProductDto(
    val productName: String?,         // @Json(name = "product_name")
    val brands: String?,              // Brand name(s)
    val imageUrl: String?,            // @Json(name = "image_url")
    val nutriscoreGrade: String?,     // @Json(name = "nutriscore_grade")
    val nutriments: NutrimentsDto?,   // Nutrition data
    val ingredientsText: String?,     // @Json(name = "ingredients_text")
    val barcode: String?              // @Json(name = "code")
)
```

### NutrimentsDto
```kotlin
data class NutrimentsDto(
    val energyKcal: Double?,      // @Json(name = "energy-kcal_100g")
    val sugars: Double?,          // @Json(name = "sugars_100g")
    val fat: Double?,             // @Json(name = "fat_100g")
    val proteins: Double?,        // @Json(name = "proteins_100g")
    val carbohydrates: Double?,   // @Json(name = "carbohydrates_100g")
    val fiber: Double?,           // @Json(name = "fiber_100g")
    val salt: Double?             // @Json(name = "salt_100g")
)
```

## Domain Models (Mapped)

### Product
```kotlin
data class Product(
    val barcode: String,
    val name: String,
    val brand: String,
    val imageUrl: String,
    val nutriscoreGrade: NutriScore,
    val nutriments: Nutriments,
    val ingredients: String
)
```

### Nutriments
```kotlin
data class Nutriments(
    val energyKcal: Double,      // Calories per 100g
    val sugars: Double,          // Sugars in grams per 100g
    val fat: Double,             // Fat in grams per 100g
    val proteins: Double,        // Protein in grams per 100g
    val carbohydrates: Double,   // Carbs in grams per 100g
    val fiber: Double,           // Fiber in grams per 100g
    val salt: Double             // Salt in grams per 100g
)
```

### NutriScore
```kotlin
enum class NutriScore(val grade: String) {
    A("A"),      // Best nutritional quality
    B("B"),
    C("C"),
    D("D"),
    E("E"),      // Poorest nutritional quality
    UNKNOWN("Unknown")
}
```

## Error Handling

### Network Errors
```kotlin
try {
    val result = repository.getProduct(barcode)
    result.fold(
        onSuccess = { product -> /* Handle success */ },
        onFailure = { exception -> /* Handle error */ }
    )
} catch (e: Exception) {
    // Network error, timeout, etc.
}
```

### Error Types
| Error | Description | Handling |
|-------|-------------|----------|
| Product Not Found | status = 0 | Show "Product not in database" |
| Network Error | No connection | Show "Check internet connection" |
| Timeout | Request timeout | Show "Request timed out, try again" |
| Parse Error | Invalid JSON | Show "Error loading product data" |

## Repository Implementation

```kotlin
suspend fun getProduct(barcode: String): Result<Product> {
    return try {
        val response = api.getProduct(barcode)
        
        if (response.isSuccessful) {
            val body = response.body()
            
            if (body?.status == 1 && body.product != null) {
                val product = body.product.toDomain()
                Result.success(product)
            } else {
                Result.failure(Exception("Product not found"))
            }
        } else {
            Result.failure(Exception("Network error: ${response.code()}"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
}
```

## Sample Barcodes for Testing

| Product | Barcode | Expected Grade |
|---------|---------|----------------|
| Coca-Cola | 5449000000996 | E |
| Nutella | 3017620422003 | E |
| Oreo | 7622210449283 | E |
| KitKat | 7613034626844 | E |
| Pringles | 5053990101979 | D |
| Yogurt (Danone) | 3033490001186 | B |
| Water (Evian) | 3068320055503 | A |

## Rate Limits

OpenFoodFacts API:
- ✅ No authentication required
- ✅ No rate limits for reasonable use
- ✅ Free and open-source
- ⚠️ Be respectful with requests
- 💡 Recommended: Add 500ms delay between requests

## API Features Not Yet Used

The OpenFoodFacts API provides many more fields:
- Allergens
- Additives
- NOVA groups
- Eco-Score
- Packaging information
- Product categories
- Labels (organic, vegan, etc.)

These can be added to the app in future updates.

## Additional Endpoints (Future Use)

### Search Products
```
GET https://world.openfoodfacts.org/cgi/search.pl?search_terms={query}&json=true
```

### Get by Category
```
GET https://world.openfoodfacts.org/category/{category}.json
```

### Get Random Product
```
GET https://world.openfoodfacts.org/api/v0/product.json
```

## References

- Official API Docs: https://wiki.openfoodfacts.org/API
- API Explorer: https://world.openfoodfacts.org/data
- GitHub: https://github.com/openfoodfacts

---

**API Version**: v0 (stable)  
**Last Updated**: November 2025
