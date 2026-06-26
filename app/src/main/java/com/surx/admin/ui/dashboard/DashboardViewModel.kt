package com.surx.admin.ui.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surx.admin.data.model.Client
import com.surx.admin.data.repository.FirebaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val firebaseRepo: FirebaseRepository
) : ViewModel() {

    private val _clients = MutableLiveData<List<Client>>(emptyList())
    val clients: LiveData<List<Client>> = _clients

    private val _onlineClients = MutableLiveData<Int>(0)
    val onlineClients: LiveData<Int> = _onlineClients

    init {
        fetchClients()
        listenClients()
    }

    private fun fetchClients() {
        viewModelScope.launch {
            val clientList = firebaseRepo.getAllClients()
            _clients.value = clientList
            _onlineClients.value = clientList.count { it.isOnline }
        }
    }

    private fun listenClients() {
        viewModelScope.launch {
            firebaseRepo.listenClients().collect { clientList ->
                _clients.value = clientList
                _onlineClients.value = clientList.count { it.isOnline }
            }
        }
    }
}