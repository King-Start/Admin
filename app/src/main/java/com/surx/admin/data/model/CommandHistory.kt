package com.surx.admin.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "command_history")
data class CommandHistory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val clientUid: String,
    val command: String,
    val payload: String,
    val status: CommandStatus,
    val timestamp: Long = System.currentTimeMillis()
)

enum class CommandStatus {
    SENT,
    DELIVERED,
    EXECUTED,
    FAILED
}