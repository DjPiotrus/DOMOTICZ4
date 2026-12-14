package com.example.domoticzwall.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.domoticzwall.domain.model.SmartDevice
import com.example.domoticzwall.domain.repository.DomoticzRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class DashboardUiState(
    val devices: List<SmartDevice> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

class DashboardViewModel(
    private val repository: DomoticzRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        startPolling()
    }

    private fun startPolling() {
        viewModelScope.launch {
            while (isActive) {
                fetchDevices()
                delay(5000L)
            }
        }
    }

    fun fetchDevices() {
        viewModelScope.launch {
            repository.getDevices()
                .onSuccess { list ->
                    _uiState.update {
                        it.copy(devices = list, isLoading = false, errorMessage = null)
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.localizedMessage)
                    }
                }
        }
    }

    fun onDeviceClicked(device: SmartDevice) {
        if (!device.isSwitchable) return

        val targetState = !device.isOn

        _uiState.update { state ->
            state.copy(
                devices = state.devices.map {
                    if (it.idx == device.idx) {
                        it.copy(isOn = targetState, status = if (targetState) "On" else "Off")
                    } else it
                }
            )
        }

        viewModelScope.launch {
            repository.toggleSwitch(device.idx, targetState)
                .onFailure {
                    fetchDevices()
                }
        }
    }

    class Factory(private val repository: DomoticzRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DashboardViewModel(repository) as T
        }
    }
}
