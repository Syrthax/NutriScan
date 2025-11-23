package com.sarthak.nutriscan.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ProductResponse(
    @Json(name = "status")
    val status: Int,
    @Json(name = "product")
    val product: ProductDto?
)

@JsonClass(generateAdapter = true)
data class ProductDto(
    @Json(name = "product_name")
    val productName: String?,
    @Json(name = "brands")
    val brands: String?,
    @Json(name = "image_url")
    val imageUrl: String?,
    @Json(name = "nutriscore_grade")
    val nutriscoreGrade: String?,
    @Json(name = "nutriments")
    val nutriments: NutrimentsDto?,
    @Json(name = "ingredients_text")
    val ingredientsText: String?,
    @Json(name = "code")
    val barcode: String?
)

@JsonClass(generateAdapter = true)
data class NutrimentsDto(
    @Json(name = "energy-kcal_100g")
    val energyKcal: Double?,
    @Json(name = "sugars_100g")
    val sugars: Double?,
    @Json(name = "fat_100g")
    val fat: Double?,
    @Json(name = "proteins_100g")
    val proteins: Double?,
    @Json(name = "carbohydrates_100g")
    val carbohydrates: Double?,
    @Json(name = "fiber_100g")
    val fiber: Double?,
    @Json(name = "salt_100g")
    val salt: Double?
)
