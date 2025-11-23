package com.sarthak.nutriscan.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.sarthak.nutriscan.data.local.dao.ScannedItemDao
import com.sarthak.nutriscan.data.local.entity.ScannedItemEntity

@Database(
    entities = [ScannedItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class NutriScanDatabase : RoomDatabase() {
    
    abstract fun scannedItemDao(): ScannedItemDao
    
    companion object {
        @Volatile
        private var INSTANCE: NutriScanDatabase? = null
        
        fun getInstance(context: Context): NutriScanDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NutriScanDatabase::class.java,
                    "nutriscan_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
