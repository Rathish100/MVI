package com.example.mvi

import android.app.Application
import com.example.networklib.ApiLibrary
import com.example.networklib.config.ApiConfig

class MviApplication : Application() {
    override fun onCreate() {
        super.onCreate()
         ApiLibrary.init(
             serviceNames = mapOf(
                 "Dog" to ApiConfig(
                     baseUrl = "https://dogapi.dog/api/v2/",
                     apiKey = "API_KEY",
                     authToken = null,
                     connectTimeoutSeconds = 30L,
                     readTimeoutSeconds = 30L,
                     retryCount = 3,
                     cacheEnabled = false,
                     cacheSizeMb = 10L,
                     isDebug = true,
                     trustAllCertificates = true
                 ),

                 "DragonBallZ" to ApiConfig(
                     baseUrl = "https://dragonball-api.com/api/",
                     apiKey = "API_KEY",
                     authToken = null,
                     connectTimeoutSeconds = 30L,
                     readTimeoutSeconds = 30L,
                     retryCount = 3,
                     cacheEnabled = false,
                     cacheSizeMb = 10L,
                     isDebug = true,
                     trustAllCertificates = true
                 )
             ),
             context = this,
             name = "Default"
         )
    }
}
