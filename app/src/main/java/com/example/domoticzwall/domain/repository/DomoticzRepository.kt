package com.example.domoticzwall.domain.repository

import com.example.domoticzwall.domain.model.SmartDevice

interface DomoticzRepository {
    suspend fun getDevices(): Result<List<SmartDevice>>
    suspend fun toggleSwitch(idx: String, turnOn: Boolean): Result<Unit>
}
