package com.sarthak.nutriscan.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scanned_items")
data class ScannedItemEntity(
    @PrimaryKey
    val barcode: String,
    val name: String,
    val brand: String,
    val imageUrl: String,
    val timestamp: Long,
    val isStarred: Boolean
)
