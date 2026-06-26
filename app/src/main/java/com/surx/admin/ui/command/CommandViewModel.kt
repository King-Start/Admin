package com.surx.admin.ui.command

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surx.admin.data.model.Command
import com.surx.admin.data.repository.FirebaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CommandResult(
    val success: Boolean,
    val message: String
)

@HiltViewModel
class CommandViewModel @Inject constructor(
    private val firebaseRepo: FirebaseRepository
) : ViewModel() {

    private val _commandResult = MutableLiveData<CommandResult>()
    val commandResult: LiveData<CommandResult> = _commandResult

    fun sendCommand(clientUid: String, commandName: String, payload: Map<String, Any> = emptyMap()) {
        viewModelScope.launch {
            if (clientUid.isEmpty()) {
                _commandResult.value = CommandResult(false, "Client UID tidak ditemukan")
                return@launch
            }

            val command = Command(commandName, payload)
            val success = firebaseRepo.sendCommand(clientUid, command)
            
            if (success) {
                _commandResult.value = CommandResult(true, "Command '$commandName' berhasil dikirim ke $clientUid")
            } else {
                _commandResult.value = CommandResult(false, "Gagal mengirim command")
            }
        }
    }
}