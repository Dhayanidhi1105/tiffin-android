package com.dhaya.tiffin.presentation.analytics

import android.util.Log

interface Analytics {
    fun trackEvent(eventName: String)
}

class LogcatAnalytics : Analytics {

    override fun trackEvent(eventName: String) {
        Log.d("TiffinAnalytics", eventName)
    }
}