package com.sarthak.nutriscan.data.repository

import com.sarthak.nutriscan.data.local.dao.ScannedItemDao
import com.sarthak.nutriscan.data.local.entity.ScannedItemEntity
import com.sarthak.nutriscan.data.mapper.toDomain
import com.sarthak.nutriscan.data.remote.OpenFoodFactsApi
import com.sarthak.nutriscan.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductRepository(
    private val api: OpenFoodFactsApi,
    private val dao: ScannedItemDao
) {
    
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
    
    suspend fun saveToHistory(product: Product) {
        val entity = ScannedItemEntity(
            barcode = product.barcode,
            name = product.name,
            brand = product.brand,
            imageUrl = product.imageUrl,
            timestamp = System.currentTimeMillis(),
            isStarred = false
        )
        dao.insertItem(entity)
    }
    
    suspend fun toggleStar(barcode: String) {
        val item = dao.getItemByBarcode(barcode)
        item?.let {
            dao.updateItem(it.copy(isStarred = !it.isStarred))
        }
    }
    
    fun getHistory(): Flow<List<ScannedItemEntity>> {
        return dao.getAllItems()
    }
    
    fun getStarredItems(): Flow<List<ScannedItemEntity>> {
        return dao.getStarredItems()
    }
    
    suspend fun isItemStarred(barcode: String): Boolean {
        return dao.getItemByBarcode(barcode)?.isStarred ?: false
    }
    
    suspend fun deleteItem(barcode: String) {
        dao.getItemByBarcode(barcode)?.let {
            dao.deleteItem(it)
        }
    }
}
