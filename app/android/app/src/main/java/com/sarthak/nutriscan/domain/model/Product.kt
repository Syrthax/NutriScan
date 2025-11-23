package com.sarthak.nutriscan.domain.model

data class Product(
    val barcode: String,
    val name: String,
    val brand: String,
    val imageUrl: String,
    val nutriscoreGrade: NutriScore,
    val nutriments: Nutriments,
    val ingredients: String
)

data class Nutriments(
    val energyKcal: Double,
    val sugars: Double,
    val fat: Double,
    val proteins: Double,
    val carbohydrates: Double,
    val fiber: Double,
    val salt: Double
)

enum class NutriScore(val grade: String) {
    A("A"),
    B("B"),
    C("C"),
    D("D"),
    E("E"),
    UNKNOWN("Unknown");
    
    companion object {
        fun fromString(value: String?): NutriScore {
            return when (value?.uppercase()) {
                "A" -> A
                "B" -> B
                "C" -> C
                "D" -> D
                "E" -> E
                else -> UNKNOWN
            }
        }
    }
}
