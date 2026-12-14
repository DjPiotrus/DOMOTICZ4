package com.example.domoticzwall.domain.model

data class SmartDevice(
    val idx: String,
    val name: String,
    val status: String,
    val isOn: Boolean,
    val isSwitchable: Boolean,
    val type: String
)
