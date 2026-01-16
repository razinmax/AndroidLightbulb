package com.example.androidlightbulb.domain

import com.example.androidlightbulb.data.repository.LightbulbRepository
import javax.inject.Inject

class SetBrightnessUseCase @Inject constructor(
    private val repository: LightbulbRepository
) {
    suspend operator fun invoke(value: Int) {
        repository.setBrightness(value)
    }
}