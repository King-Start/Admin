package com.surx.admin.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Client(
    val uid: String = "",
    val name: String = "Unknown Device",
    val model: String = "Unknown",
    val androidVersion: String = "Unknown",
    val ipAddress: String = "0.0.0.0",
    val status: ClientStatus = ClientStatus.OFFLINE,
    val lastSeen: Long = System.currentTimeMillis(),
    val isOnline: Boolean = false
) : Parcelable

enum class ClientStatus {
    ONLINE,
    OFFLINE,
    PENDING
}