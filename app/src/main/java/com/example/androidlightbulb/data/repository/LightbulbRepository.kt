package com.example.androidlightbulb.data.repository

import com.example.androidlightbulb.data.BrightnessValueDto
import com.example.androidlightbulb.data.BulbColorDto
import com.example.androidlightbulb.data.BulbStateDto
import com.example.androidlightbulb.data.api.LightbulbApi
import kotlinx.coroutines.delay
import javax.inject.Inject


class LightbulbRepository @Inject constructor(
    private val api: LightbulbApi
) {

    suspend fun turnOn() = api.turnOn()
    suspend fun turnOff() = api.turnOff()

    suspend fun getState(): BulbStateDto {
        val json = api.getState()

        return when {
            json.isJsonObject -> {
                val obj = json.asJsonObject
                BulbStateDto(obj["on"].asBoolean)
            }
            json.isJsonPrimitive && json.asJsonPrimitive.isBoolean -> {
                BulbStateDto(json.asBoolean)
            }
            json.isJsonPrimitive && json.asJsonPrimitive.isNumber -> {
                BulbStateDto(json.asInt != 0)
            }
            else -> BulbStateDto(false)
        }
    }

    suspend fun getColors() = api.getColors()
    suspend fun getColorNames() = api.getColorNames()
    suspend fun getCurrentColor(): BulbColorDto {
        return try {
            val json = api.getCurrentColor()

            when {
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    BulbColorDto(
                        id = obj["id"].asInt,
                        name = obj["name"].asString,
                        type = obj["type"].asString,
                        color = obj["color"].asString
                    )
                }

                json.isJsonPrimitive && json.asJsonPrimitive.isString -> {
                    BulbColorDto(
                        id = -1,
                        name = json.asString,
                        type = "unknown",
                        color = "#000000"
                    )
                }

                else -> BulbColorDto(-1, "Unknown", "unknown", "#000000")
            }
        } catch (e: Exception) {
            BulbColorDto(-1, "Off", "unknown", "#000000")
        }
    }

    suspend fun setColor(color: BulbColorDto) =
        api.setColor(color.name)

    suspend fun getBrightnessLevels() = api.getBrightnessLevels()
    suspend fun getCurrentBrightness(): BrightnessValueDto {
        return try {
            val json = api.getCurrentBrightness()

            when {
                json.isJsonObject -> {
                    val obj = json.asJsonObject
                    BrightnessValueDto(obj["value"].asInt)
                }

                json.isJsonPrimitive && json.asJsonPrimitive.isNumber -> {
                    BrightnessValueDto(json.asInt)
                }

                else -> BrightnessValueDto(0)
            }
        } catch (e: Exception) {
            BrightnessValueDto(0)
        }
    }

    suspend fun setBrightness(value: Int) =
        api.setBrightness(value)
}