package com.surx.admin.ui.telemetry

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.surx.admin.data.model.Telemetry
import com.surx.admin.data.repository.FirebaseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TelemetryViewModel @Inject constructor(
    private val firebaseRepo: FirebaseRepository
) : ViewModel() {

    private val _telemetry = MutableLiveData<Telemetry>()
    val telemetry: LiveData<Telemetry> = _telemetry

    fun listenToClient(clientUid: String) {
        viewModelScope.launch {
            firebaseRepo.listenTelemetry(clientUid).collect { telemetry ->
                _telemetry.value = telemetry
            }
        }
    }
}