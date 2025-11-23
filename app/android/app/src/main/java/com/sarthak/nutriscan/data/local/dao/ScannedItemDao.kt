package com.sarthak.nutriscan.data.local.dao

import androidx.room.*
import com.sarthak.nutriscan.data.local.entity.ScannedItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScannedItemDao {
    
    @Query("SELECT * FROM scanned_items ORDER BY timestamp DESC")
    fun getAllItems(): Flow<List<ScannedItemEntity>>
    
    @Query("SELECT * FROM scanned_items WHERE isStarred = 1 ORDER BY timestamp DESC")
    fun getStarredItems(): Flow<List<ScannedItemEntity>>
    
    @Query("SELECT * FROM scanned_items WHERE barcode = :barcode LIMIT 1")
    suspend fun getItemByBarcode(barcode: String): ScannedItemEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: ScannedItemEntity)
    
    @Update
    suspend fun updateItem(item: ScannedItemEntity)
    
    @Delete
    suspend fun deleteItem(item: ScannedItemEntity)
    
    @Query("DELETE FROM scanned_items")
    suspend fun deleteAllItems()
}
