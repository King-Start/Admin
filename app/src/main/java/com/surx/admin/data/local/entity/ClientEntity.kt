package com.surx.admin.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clients")
data class ClientEntity(
    @PrimaryKey
    val uid: String,
    val name: String,
    val model: String,
    val androidVersion: String,
    val ipAddress: String,
    val isOnline: Boolean,
    val lastSeen: Long
)