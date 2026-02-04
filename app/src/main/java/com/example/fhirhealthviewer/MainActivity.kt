package com.example.fhirhealthviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fhirhealthviewer.core.network.ApiClient
import com.example.fhirhealthviewer.data.api.FhirApi
import com.example.fhirhealthviewer.data.repository.PatientRepository
import com.example.fhirhealthviewer.ui.navigation.AppNavGraph
import com.example.fhirhealthviewer.ui.theme.FHIRHealthViewerTheme
import com.example.fhirhealthviewer.ui.viewmodel.PatientViewModel
import com.example.fhirhealthviewer.ui.viewmodel.PatientViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val api = ApiClient.retrofit.create(FhirApi::class.java)
        val repo = PatientRepository(api)
        val factory = PatientViewModelFactory(repo)

        setContent {
            FHIRHealthViewerTheme {
                val vm = viewModel<PatientViewModel>(factory = factory)
                AppNavGraph(viewModel = vm)
            }
        }
    }
}