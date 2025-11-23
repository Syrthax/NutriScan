package com.sarthak.nutriscan

import android.app.Application
import com.sarthak.nutriscan.data.local.NutriScanDatabase
import com.sarthak.nutriscan.data.remote.OpenFoodFactsApi
import com.sarthak.nutriscan.data.repository.ProductRepository
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.util.concurrent.TimeUnit

class NutriScanApplication : Application() {
    
    lateinit var repository: ProductRepository
        private set
    
    override fun onCreate() {
        super.onCreate()
        
        // Initialize database
        val database = NutriScanDatabase.getInstance(this)
        
        // Initialize Moshi
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
        
        // Initialize OkHttp
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
        
        // Initialize Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl(OpenFoodFactsApi.BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
        
        val api = retrofit.create(OpenFoodFactsApi::class.java)
        
        // Initialize Repository
        repository = ProductRepository(api, database.scannedItemDao())
    }
}
