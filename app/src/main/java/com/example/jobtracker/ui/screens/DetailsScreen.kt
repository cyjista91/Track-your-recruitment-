package com.example.jobtracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.jobtracker.data.model.JobApplication

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    jobApplication: JobApplication?,
    onSaveClicked: (JobApplication) -> Unit
) {
    var company by remember { mutableStateOf(jobApplication?.company ?: "") }
    var position by remember { mutableStateOf(jobApplication?.position ?: "") }
    var url by remember { mutableStateOf(jobApplication?.url ?: "") }
    var status by remember { mutableStateOf(jobApplication?.status ?: "SENT") }
    var dateSent by remember { mutableStateOf(jobApplication?.dateSent ?: System.currentTimeMillis()) }
    var notes by remember { mutableStateOf(jobApplication?.notes ?: "") }
    var interviewDate by remember { mutableStateOf(jobApplication?.interviewDate) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(value = company, onValueChange = { company = it }, label = { Text("Company") })
        OutlinedTextField(value = position, onValueChange = { position = it }, label = { Text("Position") })
        OutlinedTextField(value = url, onValueChange = { url = it }, label = { Text("URL") })
        // Add status dropdown, date pickers, notes field, and save button here
        Button(onClick = {
            val updatedJobApplication = JobApplication(
                id = jobApplication?.id ?: 0,
                company = company,
                position = position,
                url = url,
                status = status,
                dateSent = dateSent,
                notes = notes,
                interviewDate = interviewDate
            )
            onSaveClicked(updatedJobApplication)
        }) {
            Text("Save")
        }
    }
}