package com.example.androidlightbulb.presenter.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.androidlightbulb.data.BulbBrightnessLevelDto
import com.example.androidlightbulb.data.BulbColorDto
import com.example.androidlightbulb.data.repository.LightbulbRepository
import com.example.androidlightbulb.domain.SetBrightnessUseCase
import com.example.androidlightbulb.domain.SetColorUseCase
import com.example.androidlightbulb.domain.SetLightbulbStateUseCase
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel @Inject constructor(
    private val setLampPower: SetLightbulbStateUseCase,
    private val setBrightness: SetBrightnessUseCase,
    private val setColor: SetColorUseCase,
    private val repository: LightbulbRepository
) : ViewModel() {

    private val _isOn = MutableLiveData<Boolean>()
    val isOn: LiveData<Boolean> = _isOn

    private val _brightness = MutableLiveData<Int>()
    val brightness: LiveData<Int> = _brightness

    private val _brightnessConfig = MutableLiveData<BulbBrightnessLevelDto>()
    val brightnessConfig: LiveData<BulbBrightnessLevelDto> = _brightnessConfig

    private val _colorNames = MutableLiveData<List<String>>()
    val colorNames: LiveData<List<String>> = _colorNames

    private val _currentColorName = MutableLiveData<String>()
    val currentColorName: LiveData<String> = _currentColorName

    private var brightnessJob: Job? = null

    init {
        loadInitialState()
    }

    private fun loadInitialState() {
        viewModelScope.launch {
            _isOn.value = repository.getState().on
            _brightness.value = repository.getCurrentBrightness().value
            _brightnessConfig.value = repository.getBrightnessLevels()
            _colorNames.value = repository.getColorNames()
            _currentColorName.value = repository.getCurrentColor().name
        }
    }

    fun onPowerChanged(isOn: Boolean) {
        _isOn.value = isOn
        viewModelScope.launch {
            setLampPower(isOn)
        }
    }

    fun onBrightnessChanged(value: Int) {
        _brightness.value = value

        brightnessJob?.cancel()
        brightnessJob = viewModelScope.launch {
            delay(300)
            setBrightness(value)
        }
    }

    fun onColorNameSelected(name: String) {
        _currentColorName.value = name
        viewModelScope.launch {
            val colors = repository.getColors()
            val color = colors.firstOrNull { it.name.equals(name, ignoreCase = true) }

            if (color != null) {
                setColor(color)
            } else {
                Log.e("MainViewModel", "Color not found: $name. Available: ${colors.map { it.name }}")
            }
        }
    }
}