package com.surx.admin.ui.settings

import androidx.lifecycle.ViewModel
import com.surx.admin.utils.PreferencesManager
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager,
    private val auth: FirebaseAuth
) : ViewModel() {

    fun logout() {
        auth.signOut()
        preferencesManager.clear()
        preferencesManager.setLoggedIn(false)
    }

    fun clearCache() {
        preferencesManager.clear()
    }
}