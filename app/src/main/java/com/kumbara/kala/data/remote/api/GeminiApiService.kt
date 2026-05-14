package com.kumbara.kala.data.remote.api

import com.kumbara.kala.data.remote.dto.GeminiRequest
import com.kumbara.kala.data.remote.dto.GeminiResponse
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

/**
 * Retrofit service interface for Google Gemini API.
 * Uses query parameter for API key authentication.
 */
interface GeminiApiService {

    @POST("v1beta/models/gemini-2.5-flash:generateContent")
    suspend fun generateContent(
        @Query("key") apiKey: String,
        @Body request: GeminiRequest
    ): GeminiResponse
}
