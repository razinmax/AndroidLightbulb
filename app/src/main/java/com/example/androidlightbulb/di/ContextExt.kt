package com.example.androidlightbulb.di

import android.content.Context
import com.example.androidlightbulb.App

val Context.appComponent: AppComponent
    get() = (applicationContext as App).appComponent