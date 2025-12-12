package com.example.base.feature.splash.di

import com.example.base.feature.splash.data.repository.SplashRepository
import com.example.base.feature.splash.data.repository.SplashRepositoryImpl
import com.example.base.feature.splash.data.source.remote.api.SplashApiService
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class HomeModule {

    @Binds
    @Singleton
    abstract fun bindSplashRepository(
       splashRepositoryImpl: SplashRepositoryImpl
    ): SplashRepository

     companion object {
         @Provides
         @Singleton
         fun provideHomeApiService(retrofit: Retrofit): SplashApiService {
             return retrofit.create(SplashApiService::class.java)
         }
     }
}

