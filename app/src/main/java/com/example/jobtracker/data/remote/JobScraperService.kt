package com.example.jobtracker.data.remote

import retrofit2.http.GET
import retrofit2.http.Url

interface JobScraperService {
    @GET
    suspend fun getHtml(@Url url: String): String
}