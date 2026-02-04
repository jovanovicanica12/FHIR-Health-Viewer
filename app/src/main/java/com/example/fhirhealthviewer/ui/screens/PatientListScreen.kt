package com.example.fhirhealthviewer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fhirhealthviewer.data.model.Patient
import com.example.fhirhealthviewer.ui.theme.BlackColor
import com.example.fhirhealthviewer.ui.theme.GrayColor
import com.example.fhirhealthviewer.ui.theme.OrangeColor
import com.example.fhirhealthviewer.ui.theme.WhiteColor
import com.example.fhirhealthviewer.ui.viewmodel.PatientViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientListScreen(
    viewModel: PatientViewModel,
    onPatientClick: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadPatients()
    }

    val filteredPatients = remember(state.patients, query) {
        val q = query.trim().lowercase(Locale.getDefault())
        if (q.isBlank()) state.patients
        else state.patients.filter { it.fullName.lowercase(Locale.getDefault()).contains(q) }
    }

    Scaffold(
        containerColor = BlackColor,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Patients", color = WhiteColor) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = BlackColor
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BlackColor)
                .padding(padding)
                .padding(16.dp)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = WhiteColor
                    )
                }

                state.error != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "Error: ${state.error}", color = WhiteColor)
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = { viewModel.loadPatients() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OrangeColor,
                                contentColor = WhiteColor
                            )
                        ) { Text("Retry") }
                    }
                }

                else -> {
                    Column {
                        PatientSearchBar(query = query, onQueryChange = { query = it })
                        Spacer(modifier = Modifier.height(12.dp))
                        PatientList(
                            patients = filteredPatients,
                            onPatientClick = onPatientClick
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PatientSearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        placeholder = { Text("Search patients...", color = WhiteColor.copy(alpha = 0.7f)) },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = WhiteColor
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = GrayColor,
            unfocusedContainerColor = GrayColor,
            disabledContainerColor = GrayColor,
            focusedTextColor = WhiteColor,
            unfocusedTextColor = WhiteColor,
            cursorColor = WhiteColor,
            focusedBorderColor = GrayColor,
            unfocusedBorderColor = GrayColor,
            focusedLeadingIconColor = WhiteColor,
            unfocusedLeadingIconColor = WhiteColor,
            focusedPlaceholderColor = WhiteColor.copy(alpha = 0.7f),
            unfocusedPlaceholderColor = WhiteColor.copy(alpha = 0.7f)
        )
    )
}

@Composable
private fun PatientList(
    patients: List<Patient>,
    onPatientClick: (String) -> Unit
) {
    if (patients.isEmpty()) {
        Text(text = "No patients found.", color = WhiteColor)
        return
    }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(patients) { patient ->
            PatientItem(
                patient = patient,
                onClick = { onPatientClick(patient.id) }
            )
        }
    }
}

@Composable
private fun PatientItem(
    patient: Patient,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = GrayColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .padding(16.dp)
        ) {
            Text(patient.fullName, style = MaterialTheme.typography.titleMedium, color = WhiteColor)
            Spacer(modifier = Modifier.height(6.dp))
            Text("Birth date: ${patient.birthDate ?: "N/A"}", style = MaterialTheme.typography.bodyMedium, color = WhiteColor)
            Spacer(modifier = Modifier.height(4.dp))
            Text("ID: ${patient.id}", style = MaterialTheme.typography.bodySmall, color = WhiteColor)
        }
    }
}