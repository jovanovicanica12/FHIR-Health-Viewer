package com.example.fhirhealthviewer.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fhirhealthviewer.data.model.Observation
import com.example.fhirhealthviewer.data.model.Patient
import com.example.fhirhealthviewer.data.repository.PatientRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException

data class PatientUiState(
    val isLoading: Boolean = false,
    val patients: List<Patient> = emptyList(),
    val error: String? = null,

    val isObsLoading: Boolean = false,
    val observations: List<Observation> = emptyList(),
    val obsError: String? = null,
    val obsForPatientId: String? = null
)

class PatientViewModel(
    private val repository: PatientRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PatientUiState())
    val state: StateFlow<PatientUiState> = _state

    fun loadPatients() {
        _state.value = _state.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                val result = repository.getPatients()
                _state.value = _state.value.copy(
                    isLoading = false,
                    patients = result,
                    error = null
                )
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = e.message ?: "Unknown error"
                )
            }
        }
    }

    fun loadObservations(patientId: String) {
        _state.value = _state.value.copy(
            isObsLoading = true,
            obsError = null,
            observations = emptyList(),
            obsForPatientId = patientId
        )

        viewModelScope.launch {
            try {
                val result = repository.getObservations(patientId)
                _state.value = _state.value.copy(
                    isObsLoading = false,
                    observations = result,
                    obsError = null,
                    obsForPatientId = patientId
                )
            } catch (e: Exception) {
                val msg = when (e) {
                    is HttpException -> "HTTP ${e.code()}: ${e.message()}"
                    else -> e.message ?: "Unknown error"
                }

                _state.value = _state.value.copy(
                    isObsLoading = false,
                    obsError = msg,
                    observations = emptyList(),
                    obsForPatientId = patientId
                )
            }
        }
    }
}