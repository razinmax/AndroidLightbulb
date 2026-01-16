package com.example.androidlightbulb.domain

import com.example.androidlightbulb.data.repository.LightbulbRepository
import javax.inject.Inject

class SetLightbulbStateUseCase @Inject constructor(
private val repository: LightbulbRepository
) {
    suspend operator fun invoke(isOn: Boolean) {
        if (isOn) {
            repository.turnOn()
        } else {
            repository.turnOff()
        }
    }
}