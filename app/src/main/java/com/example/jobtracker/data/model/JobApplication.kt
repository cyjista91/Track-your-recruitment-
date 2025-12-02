package com.example.jobtracker.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "job_applications")
data class JobApplication(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val company: String,
    val position: String,
    val url: String,
    val status: String,
    val dateSent: Long,
    val notes: String?,
    val interviewDate: Long?
)