package com.sarthak.nutriscan.data.remote

import com.sarthak.nutriscan.data.remote.dto.ProductResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface OpenFoodFactsApi {
    
    @GET("api/v0/product/{barcode}.json")
    suspend fun getProduct(
        @Path("barcode") barcode: String
    ): Response<ProductResponse>
    
    companion object {
        const val BASE_URL = "https://world.openfoodfacts.org/"
    }
}
