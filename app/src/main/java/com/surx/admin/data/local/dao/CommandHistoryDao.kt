package com.surx.admin.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.surx.admin.data.model.CommandHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface CommandHistoryDao {
    @Query("SELECT * FROM command_history WHERE clientUid = :clientUid ORDER BY timestamp DESC")
    fun getCommandHistory(clientUid: String): Flow<List<CommandHistory>>

    @Insert
    suspend fun insertCommand(command: CommandHistory)

    @Query("DELETE FROM command_history WHERE clientUid = :clientUid")
    suspend fun clearHistory(clientUid: String)
}