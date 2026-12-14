package com.example.domoticzwall.data.repository

import com.example.domoticzwall.data.remote.DomoticzApi
import com.example.domoticzwall.domain.model.SmartDevice
import com.example.domoticzwall.domain.repository.DomoticzRepository

class DomoticzRepositoryImpl(
    private val api: DomoticzApi
) : DomoticzRepository {

    override suspend fun getDevices(): Result<List<SmartDevice>> = runCatching {
        val response = api.getDevices()
        if (response.status != "OK") {
            throw Exception("Błąd odpowiedzi Domoticza: ${response.status}")
        }
        response.result.orEmpty().map { dto ->
            val currentStatus = dto.status ?: dto.data ?: "Unknown"
            val isOn = currentStatus.equals("On", ignoreCase = true) ||
                       currentStatus.startsWith("Set Level", ignoreCase = true)

            val isSwitchable = dto.switchType != null ||
                               dto.type?.contains("Light", ignoreCase = true) == true

            SmartDevice(
                idx = dto.idx,
                name = dto.name,
                status = currentStatus,
                isOn = isOn,
                isSwitchable = isSwitchable,
                type = dto.type ?: "Device"
            )
        }
    }

    override suspend fun toggleSwitch(idx: String, turnOn: Boolean): Result<Unit> = runCatching {
        val cmd = if (turnOn) "On" else "Off"
        val response = api.switchLight(idx = idx, switchCmd = cmd)
        if (response.status != "OK") {
            throw Exception("Nie udało się przełączyć urządzenia $idx")
        }
    }
}
