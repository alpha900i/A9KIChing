package com.alpha900i.a9ikiching

import android.app.Application
import com.alpha900i.a9ikiching.data.AppContainer
import com.alpha900i.a9ikiching.data.DataSource
import com.alpha900i.a9ikiching.data.DefaultAppContainer

class IChingApplication : Application() {
    lateinit var container: AppContainer
    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(
            DataSource(this)
        )
    }
}
