package com.plsk124.androidtemplate

import android.app.Application

import com.skydoves.compose.stability.runtime.ComposeStabilityAnalyzer

class MyApp: Application() {

    override fun onCreate() {
        super.onCreate()
        // Enable recomposition tracking ONLY in debug builds
        ComposeStabilityAnalyzer.setEnabled(BuildConfig.DEBUG)

    }
}