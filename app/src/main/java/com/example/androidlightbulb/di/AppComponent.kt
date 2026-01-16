package com.example.androidlightbulb.di

import com.example.androidlightbulb.presenter.ui.MainFragment
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        NetworkModule::class,
        ViewModelModule::class
    ]
)
interface AppComponent {
    fun inject(fragment: MainFragment)
}