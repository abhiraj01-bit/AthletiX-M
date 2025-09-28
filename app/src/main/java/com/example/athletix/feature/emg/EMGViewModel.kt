package com.example.athletix.feature.emg

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.math.sin

class EMGViewModel : ViewModel() {
    private val _samples = MutableStateFlow(List(200) { 0f })
    val samples: StateFlow<List<Float>> = _samples

    private val _running = MutableStateFlow(false)
    val running: StateFlow<Boolean> = _running

    fun start() {
        if (_running.value) return
        _running.value = true
        viewModelScope.launch {
            var t = 0f
            while (_running.value) {
                // Simulated EMG signal combining sine + noise (50Hz sampling visualized ~10Hz UI)
                val value = ((sin(t) + sin(t * 3.1f) * 0.4f) * 0.5f + (Math.random().toFloat() - 0.5f) * 0.2f)
                val normalized = (value.coerceIn(-1f, 1f) + 1f) / 2f // 0..1
                val list = _samples.value.toMutableList()
                list.removeAt(0)
                list.add(normalized)
                _samples.value = list
                t += 0.25f
                delay(100L)
            }
        }
    }

    fun stop() { _running.value = false }
}
