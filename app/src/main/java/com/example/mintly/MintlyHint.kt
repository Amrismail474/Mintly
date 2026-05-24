package com.example.mintly

import android.app.Application
import com.google.firebase.FirebaseApp
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class MintlyHilt : Application() {
    override fun onCreate() {
        super.onCreate()

    }


}