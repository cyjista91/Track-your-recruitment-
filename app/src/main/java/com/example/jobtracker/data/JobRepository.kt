package com.example.jobtracker.data

import com.example.jobtracker.data.local.JobApplicationDao
import com.example.jobtracker.data.model.JobApplication
import com.example.jobtracker.data.remote.JobScraperService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.jsoup.Jsoup

class JobRepository(
    private val jobApplicationDao: JobApplicationDao,
    private val jobScraperService: JobScraperService
) {

    suspend fun scrapeUrl(url: String): Result<Pair<String, String>> {
        return withContext(Dispatchers.IO) {
            try {
                val html = jobScraperService.getHtml(url)
                val doc = Jsoup.parse(html)
                val position = doc.select("title").first()?.text() ?: doc.select("meta[property=og:title]").attr("content")
                val company = doc.select("meta[property=og:site_name]").attr("content")
                Result.success(position to company)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    fun getAllJobApplications() = jobApplicationDao.getAllJobApplications()

    suspend fun insert(jobApplication: JobApplication) {
        jobApplicationDao.insert(jobApplication)
    }

    suspend fun delete(jobApplication: JobApplication) {
        jobApplicationDao.delete(jobApplication)
    }

import androidx.sqlite.db.SimpleSQLiteQuery

    fun getJobApplications(
        searchQuery: String,
        statusFilter: List<String>,
        sortOrder: String
    ): Flow<List<JobApplication>> {
        val query = StringBuilder("SELECT * FROM job_applications")
        val args = mutableListOf<Any>()

        if (searchQuery.isNotEmpty() || statusFilter.isNotEmpty()) {
            query.append(" WHERE")
        }

        if (searchQuery.isNotEmpty()) {
            query.append(" (company LIKE ? OR position LIKE ?)")
            args.add("%$searchQuery%")
            args.add("%$searchQuery%")
        }

        if (statusFilter.isNotEmpty()) {
            if (searchQuery.isNotEmpty()) {
                query.append(" AND")
            }
            query.append(" status IN (")
            statusFilter.forEachIndexed { index, status ->
                query.append("?")
                if (index < statusFilter.size - 1) {
                    query.append(",")
                }
                args.add(status)
            }
            query.append(")")
        }

        query.append(" ORDER BY dateSent $sortOrder")

        return jobApplicationDao.getJobApplications(SimpleSQLiteQuery(query.toString(), args.toTypedArray()))
    }
}