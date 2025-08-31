package com.example.base.core.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

object DatabaseModule {

    @Module
    @InstallIn(SingletonComponent::class) // 앱의 생명주기 동안 유지되도록 설정
    object DatabaseModule {
//        @Provides
//        @Singleton
//        fun provideAppDatabase(
//            @ApplicationContext context: Context
//        ): AppDatabase {
//            return Room.databaseBuilder(
//                context,
//                AppDatabase::class.java,
//                "app_database.db" // DB 파일 이름
//            )
//                .fallbackToDestructiveMigration()
//                .build()
//        }
//
//        @Provides
//        fun provideHomeDao(appDatabase: AppDatabase): HomeDao {
//            return appDatabase.homeDao()
//        }
//
//        @Provides
//        fun provideSettingsDao(appDatabase: AppDatabase): SettingsDao {
//            return appDatabase.settingsDao()
//        }
    }

}