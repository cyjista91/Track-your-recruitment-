package com.example.jobtracker.di

import android.content.Context
import com.example.jobtracker.security.AuthenticationManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SecurityModule {

    @Provides
    @Singleton
    fun provideAuthenticationManager(@ApplicationContext context: Context): AuthenticationManager {
        return AuthenticationManager(context)
    }
}