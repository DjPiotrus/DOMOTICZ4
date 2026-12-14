package com.example.domoticzwall.data.remote.dto

import com.google.gson.annotations.SerializedName

data class DomoticzResponseDto(
    @SerializedName("status") val status: String,
    @SerializedName("result") val result: List<DeviceDto>?
)

data class DeviceDto(
    @SerializedName("idx") val idx: String,
    @SerializedName("Name") val name: String,
    @SerializedName("Status") val status: String?,
    @SerializedName("Data") val data: String?,
    @SerializedName("Type") val type: String?,
    @SerializedName("SwitchType") val switchType: String?
)
