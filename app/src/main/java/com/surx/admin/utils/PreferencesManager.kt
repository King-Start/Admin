package com.surx.admin.utils

import android.content.Context
import android.content.SharedPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences = 
        context.getSharedPreferences(Constants.PREF_NAME, Context.MODE_PRIVATE)

    fun setLoggedIn(isLoggedIn: Boolean) {
        prefs.edit().putBoolean(Constants.PREF_IS_LOGGED_IN, isLoggedIn).apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(Constants.PREF_IS_LOGGED_IN, false)
    }

    fun saveAdminUid(uid: String) {
        prefs.edit().putString(Constants.PREF_ADMIN_UID, uid).apply()
    }

    fun getAdminUid(): String {
        return prefs.getString(Constants.PREF_ADMIN_UID, "") ?: ""
    }

    fun saveAdminEmail(email: String) {
        prefs.edit().putString(Constants.PREF_ADMIN_EMAIL, email).apply()
    }

    fun getAdminEmail(): String {
        return prefs.getString(Constants.PREF_ADMIN_EMAIL, "") ?: ""
    }

    fun clear() {
        prefs.edit().clear().apply()
    }
}