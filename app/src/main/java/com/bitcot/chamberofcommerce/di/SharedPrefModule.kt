package com.bitcot.chamberofcommerce.di

import android.content.Context
import com.bitcot.chamberofcommerce.managers.SharedPrefManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SharedPrefModule {

    @Provides
    @Singleton
    fun provideSharedPref(@ApplicationContext context: Context): SharedPrefManager {
        return SharedPrefManager.getInstance(context)
    }

//    @Singleton
//    @Provides
//    fun provideSharedPrefManager(): SharedPrefManager {
//        return SharedPrefManager()
//    }
}