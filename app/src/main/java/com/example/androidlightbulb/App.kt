package com.example.androidlightbulb

import android.app.Application
import com.example.androidlightbulb.di.AppComponent
import com.example.androidlightbulb.di.DaggerAppComponent

class App : Application() {

    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()

        appComponent = DaggerAppComponent.create()
    }
}
