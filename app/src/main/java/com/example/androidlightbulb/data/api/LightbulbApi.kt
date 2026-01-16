package com.example.androidlightbulb.data.api

import com.example.androidlightbulb.data.BrightnessValueDto
import com.example.androidlightbulb.data.BulbBrightnessLevelDto
import com.example.androidlightbulb.data.BulbColorDto
import com.example.androidlightbulb.data.BulbStateDto
import com.google.gson.JsonElement
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface LightbulbApi {

    @POST("state/on")
    suspend fun turnOn(): Boolean

    @POST("state/off")
    suspend fun turnOff(): Boolean

    @GET("state/")
    suspend fun getState(): JsonElement

    @GET("color/")
    suspend fun getColors(): List<BulbColorDto>

    @GET("color/names_only")
    suspend fun getColorNames(): List<String>

    @GET("color/current")
    suspend fun getCurrentColor(): JsonElement

    @POST("color/")
    suspend fun setColor(
        @Query("color") colorName: String
    ): Boolean


    @GET("brightness/")
    suspend fun getBrightnessLevels(): BulbBrightnessLevelDto

    @GET("brightness/current")
    suspend fun getCurrentBrightness(): JsonElement

    @POST("brightness/")
    suspend fun setBrightness(
        @Query("level") level: Int
    ): Boolean
}