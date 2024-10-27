package com.example.parking.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("visitor-pass-guard", "engine ready=$ok ($message)") }
    }
}
