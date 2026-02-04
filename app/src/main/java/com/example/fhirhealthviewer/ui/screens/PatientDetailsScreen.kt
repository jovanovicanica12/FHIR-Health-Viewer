package com.example.fhirhealthviewer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fhirhealthviewer.data.model.Observation
import com.example.fhirhealthviewer.ui.theme.BlackColor
import com.example.fhirhealthviewer.ui.theme.GrayColor
import com.example.fhirhealthviewer.ui.theme.OrangeColor
import com.example.fhirhealthviewer.ui.theme.WhiteColor
import com.example.fhirhealthviewer.ui.viewmodel.PatientViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientDetailsScreen(
    patientId: String,
    viewModel: PatientViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    val patient = state.patients.firstOrNull { it.id == patientId }

    var showObs by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = BlackColor,
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Patient details", color = WhiteColor) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Outlined.ArrowBack,
                            contentDescription = "Back",
                            tint = WhiteColor
                        )
                    }
                },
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
            if (patient == null) {
                Text("Patient not found.", color = WhiteColor, modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = GrayColor),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(patient.fullName, style = MaterialTheme.typography.titleLarge, color = WhiteColor)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text("Birth date: ${patient.birthDate ?: "N/A"}", color = WhiteColor)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text("ID: ${patient.id}", color = WhiteColor)
                            }
                        }
                    }
                    item {
                        Button(
                            onClick = {
                                if (showObs) {
                                    showObs = false
                                } else {
                                    showObs = true
                                    viewModel.loadObservations(patientId)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OrangeColor,
                                contentColor = WhiteColor
                            ),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (showObs) "Hide observations" else "Show observations")
                        }
                    }
                    if (showObs) {
                        item {
                            Text(
                                text = "Observations",
                                color = WhiteColor,
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        when {
                            state.isObsLoading && state.obsForPatientId == patientId -> {
                                item {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        CircularProgressIndicator(color = WhiteColor)
                                    }
                                }
                            }

                            state.obsError != null && state.obsForPatientId == patientId -> {
                                item {
                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = GrayColor),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(16.dp)) {
                                            Text("Error: ${state.obsError}", color = WhiteColor)
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Button(
                                                onClick = { viewModel.loadObservations(patientId) },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = OrangeColor,
                                                    contentColor = WhiteColor
                                                )
                                            ) {
                                                Text("Retry observations")
                                            }
                                        }
                                    }
                                }
                            }

                            state.obsForPatientId == patientId && state.observations.isEmpty() -> {
                                item {
                                    Text("No observations found.", color = WhiteColor)
                                }
                            }

                            state.obsForPatientId == patientId -> {
                                items(state.observations.size) { index ->
                                    val obs = state.observations[index]
                                    ObservationItem(obs = obs)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ObservationItem(obs: Observation) {
    Card(
        colors = CardDefaults.cardColors(containerColor = GrayColor),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(obs.title, color = WhiteColor, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(6.dp))
            Text("Value: ${obs.valueText}", color = WhiteColor)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Date: ${obs.date ?: "N/A"}", color = WhiteColor, style = MaterialTheme.typography.bodySmall)
        }
    }
}
