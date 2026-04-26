package com.example.mvi

import android.app.Application
import com.example.networklib.ApiLibrary
import com.example.networklib.config.ApiConfig

class MviApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        ApiLibrary.init(
            config = ApiConfig(
                baseUrl = "https://dogapi.dog/api/v2/",
                apiKey = "YOUR_API_KEY_HERE",
                authToken = null,
                connectTimeoutSeconds = 30L,
                readTimeoutSeconds = 30L,
                retryCount = 3,
                cacheEnabled = false,
                cacheSizeMb = 10L,
                isDebug = true
            ),
            context = this
        )
        // Initialize libraries or global state here
    }
}
