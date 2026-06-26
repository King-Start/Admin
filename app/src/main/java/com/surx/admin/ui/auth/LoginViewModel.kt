package com.surx.admin.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.surx.admin.utils.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

data class LoginResult(
    val success: Boolean,
    val message: String? = null,
    val uid: String? = null
)

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val auth: FirebaseAuth,
    private val preferencesManager: PreferencesManager
) : ViewModel() {

    private val _loginResult = MutableStateFlow<LoginResult?>(null)
    val loginResult: StateFlow<LoginResult?> = _loginResult

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->
                        if (task.isSuccessful) {
                            val uid = auth.currentUser?.uid
                            preferencesManager.saveAdminUid(uid ?: "")
                            preferencesManager.saveAdminEmail(email)
                            preferencesManager.setLoggedIn(true)
                            _loginResult.value = LoginResult(
                                success = true,
                                message = "Login berhasil",
                                uid = uid
                            )
                        } else {
                            _loginResult.value = LoginResult(
                                success = false,
                                message = task.exception?.message ?: "Login gagal"
                            )
                        }
                        _isLoading.value = false
                    }
            } catch (e: Exception) {
                Timber.e(e, "Login error")
                _loginResult.value = LoginResult(
                    success = false,
                    message = e.message ?: "Terjadi kesalahan"
                )
                _isLoading.value = false
            }
        }
    }
}