package com.surx.admin

import android.app.Application
import com.jakewharton.timber.BuildConfig
import com.jakewharton.timber.Timber
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SurxAdminApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
    }
}