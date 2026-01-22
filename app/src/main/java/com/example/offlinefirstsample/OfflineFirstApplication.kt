package com.example.offlinefirstsample

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class OfflineFirstApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        // TODO: Add initialization here (Timber, Firebase, etc)
        // Keep this method fast - runs on main thread
    }
}