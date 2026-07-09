package com.orifbek.aimusicgenerator.network

import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.Header
import com.google.gson.JsonObject

interface MusicApiService {

    @POST("audio/speech")
    suspend fun generateMusic(
        @Header("Authorization") token: String,
        @Body request: MusicRequest
    ): MusicResponse

    @GET("models")
    suspend fun getAvailableModels(
        @Header("Authorization") token: String
    ): ModelsResponse
}

data class MusicRequest(
    val model: String = "gpt-3.5-turbo",
    val prompt: String,
    val max_tokens: Int = 1000
)

data class MusicResponse(
    val id: String,
    val object: String,
    val created: Long,
    val model: String,
    val choices: List<Choice>
)

data class Choice(
    val index: Int,
    val message: Message,
    val finish_reason: String
)

data class Message(
    val role: String,
    val content: String
)

data class ModelsResponse(
    val object: String,
    val data: List<Model>
)

data class Model(
    val id: String,
    val object: String,
    val owned_by: String
)
