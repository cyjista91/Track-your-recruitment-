package com.example.jobtracker.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobtracker.data.JobRepository
import com.example.jobtracker.data.model.JobApplication
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class JobViewModel @Inject constructor(private val repository: JobRepository) : ViewModel() {

    private val _jobApplications = MutableStateFlow<List<JobApplication>>(emptyList())
    val jobApplications = _jobApplications.asStateFlow()

    private val _scrapedData = MutableStateFlow<Pair<String, String>?>(null)
    val scrapedData = _scrapedData.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllJobApplications().collect {
                _jobApplications.value = it
            }
        }
    }

    fun scrapeUrl(url: String) {
        viewModelScope.launch {
            val result = repository.scrapeUrl(url)
            result.onSuccess {
                _scrapedData.value = it
            }
        }
    }

    fun insert(jobApplication: JobApplication) {
        viewModelScope.launch {
            repository.insert(jobApplication)
        }
    }

    fun delete(jobApplication: JobApplication) {
        viewModelScope.launch {
            repository.delete(jobApplication)
        }
    }

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _statusFilter = MutableStateFlow<List<String>>(emptyList())
    val statusFilter = _statusFilter.asStateFlow()

    private val _sortOrder = MutableStateFlow("DESC")
    val sortOrder = _sortOrder.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getJobApplications(
                _searchQuery.value,
                _statusFilter.value,
                _sortOrder.value
            ).collect {
                _jobApplications.value = it
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onStatusFilterChanged(statuses: List<String>) {
        _statusFilter.value = statuses
    }

    fun onSortOrderChanged(order: String) {
        _sortOrder.value = order
    }
}