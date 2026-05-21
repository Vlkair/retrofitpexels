package com.example.retrofitpexels.network

import com.example.retrofitpexels.model.PexelsResponse
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface PexelsApiService {
    @GET("v1/curated")
    suspend fun getCuratedPhotos(
        @Header("Authorization") apikey: String,
        @Header("Cache-Control") cacheControl: String = "no-cache",
        @Query("per_page") perPage: Int = 15,
        @Query("page") page: Int = 1
    ): PexelsResponse
}