package com.example.fhirhealthviewer.data.repository

import com.example.fhirhealthviewer.data.api.FhirApi
import com.example.fhirhealthviewer.data.model.Observation
import com.example.fhirhealthviewer.data.model.Patient
import com.example.fhirhealthviewer.data.model.toDomain

class PatientRepository(
    private val api: FhirApi
) {

    suspend fun getPatients(): List<Patient> {
        val bundle = api.getPatients()
        return bundle.entry
            .orEmpty()
            .mapNotNull { it.resource }
            .map { it.toDomain() }
    }

    suspend fun getObservations(patientId: String): List<Observation> {
        val bundle = api.getObservations(subject = "Patient/$patientId")
        return bundle.entry
            .orEmpty()
            .mapNotNull { it.resource }
            .map { it.toDomain() }
    }
}