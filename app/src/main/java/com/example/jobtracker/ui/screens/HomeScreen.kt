package com.example.jobtracker.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.jobtracker.data.model.JobApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    jobApplications: List<JobApplication>,
    searchQuery: String,
    onSearchQueryChanged: (String) -> Unit,
    onFilterChanged: (List<String>) -> Unit,
    onSortChanged: (String) -> Unit
) {
    Scaffold { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChanged,
                label = { Text("Search") }
            )
            // Add filter and sort dropdowns here
            LazyColumn {
                items(jobApplications) { jobApplication ->
                    JobApplicationItem(jobApplication = jobApplication)
                }
            }
        }
    }
}

@Composable
fun JobApplicationItem(jobApplication: JobApplication) {
    Card {
        Column {
            Text(text = jobApplication.company)
            Text(text = jobApplication.position)
            Text(text = jobApplication.status)
        }
    }
}