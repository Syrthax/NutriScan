package com.sarthak.nutriscan.data.mapper

import com.sarthak.nutriscan.data.remote.dto.ProductDto
import com.sarthak.nutriscan.domain.model.NutriScore
import com.sarthak.nutriscan.domain.model.Nutriments
import com.sarthak.nutriscan.domain.model.Product

fun ProductDto.toDomain(): Product {
    return Product(
        barcode = barcode ?: "",
        name = productName ?: "Unknown Product",
        brand = brands ?: "Unknown Brand",
        imageUrl = imageUrl ?: "",
        nutriscoreGrade = NutriScore.fromString(nutriscoreGrade),
        nutriments = Nutriments(
            energyKcal = nutriments?.energyKcal ?: 0.0,
            sugars = nutriments?.sugars ?: 0.0,
            fat = nutriments?.fat ?: 0.0,
            proteins = nutriments?.proteins ?: 0.0,
            carbohydrates = nutriments?.carbohydrates ?: 0.0,
            fiber = nutriments?.fiber ?: 0.0,
            salt = nutriments?.salt ?: 0.0
        ),
        ingredients = ingredientsText ?: "Ingredients not available"
    )
}
