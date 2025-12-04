package com.example.jobtracker.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.RawQuery
import androidx.sqlite.db.SupportSQLiteQuery
import com.example.jobtracker.data.model.JobApplication
import kotlinx.coroutines.flow.Flow

@Dao
interface JobApplicationDao {

    @Insert
    suspend fun insert(jobApplication: JobApplication)

    @Delete
    suspend fun delete(jobApplication: JobApplication)

    @Query("SELECT * FROM job_applications ORDER BY dateSent DESC")
    fun getAllJobApplications(): Flow<List<JobApplication>>

    @RawQuery(observedEntities = [JobApplication::class])
    fun getJobApplications(query: SupportSQLiteQuery): Flow<List<JobApplication>>
}