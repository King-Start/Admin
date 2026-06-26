package com.surx.admin.ui.clients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surx.admin.data.model.Client
import com.surx.admin.data.repository.FirebaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ClientsViewModel @Inject constructor(
    private val repository: FirebaseRepository
) : ViewModel() {

    private val _clients = MutableStateFlow<List<Client>>(emptyList())
    val clients: StateFlow<List<Client>> = _clients

    init {
        loadClients()
    }

    private fun loadClients() {
        viewModelScope.launch {
            // repository.getClients().collect { _clients.value = it }
        }
    }

    fun sendCommand(clientId: String, command: String) {
        viewModelScope.launch {
            repository.sendCommand(clientId, command)
        }
    }
}