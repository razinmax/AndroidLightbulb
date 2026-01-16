package com.example.androidlightbulb.domain

import com.example.androidlightbulb.data.BulbColorDto
import com.example.androidlightbulb.data.repository.LightbulbRepository
import javax.inject.Inject

class SetColorUseCase @Inject constructor(
    private val repository: LightbulbRepository
) {
    suspend operator fun invoke(color: BulbColorDto) {
        repository.setColor(color)
    }
}