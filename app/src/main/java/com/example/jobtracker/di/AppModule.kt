package com.example.jobtracker.di

import android.content.Context
import com.example.jobtracker.data.JobRepository
import com.example.jobtracker.data.local.AppDatabase
import com.example.jobtracker.data.local.JobApplicationDao
import com.example.jobtracker.data.remote.JobScraperService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    fun provideJobApplicationDao(appDatabase: AppDatabase): JobApplicationDao {
        return appDatabase.jobApplicationDao()
    }

    @Provides
    @Singleton
    fun provideJobRepository(
        jobApplicationDao: JobApplicationDao,
        jobScraperService: JobScraperService
    ): JobRepository {
        return JobRepository(jobApplicationDao, jobScraperService)
    }
}