package com.gramavasathi

import android.app.Application
import com.google.firebase.FirebaseApp

class GramaVasathiApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
