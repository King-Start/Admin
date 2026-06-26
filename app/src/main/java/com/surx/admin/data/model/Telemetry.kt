package com.surx.admin.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Telemetry(
    val battery: Int = 0,
    val location: String? = null,
    val networkType: String? = null,
    val isCharging: Boolean = false,
    val signalStrength: Int = 0,
    val wifiSSID: String? = null,
    val lastUpdate: Long = System.currentTimeMillis()
) : Parcelable