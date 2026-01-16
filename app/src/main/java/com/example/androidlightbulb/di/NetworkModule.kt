package com.example.androidlightbulb.di

import com.example.androidlightbulb.data.api.LightbulbApi
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import com.example.androidlightbulb.BuildConfig

@Module
class NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides
    @Singleton
    fun provideLampApi(retrofit: Retrofit): LightbulbApi =
        retrofit.create(LightbulbApi::class.java)
}

