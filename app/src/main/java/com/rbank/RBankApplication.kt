package com.rbank

import android.app.Application
import com.rbank.core.crash.initSentry
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RBankApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initSentry(this)
    }
}
