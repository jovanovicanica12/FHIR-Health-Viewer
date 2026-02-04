package com.example.fhirhealthviewer.data.api

import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Query

interface FhirApi {

    @GET("Patient?_count=30&_summary=true")
    suspend fun getPatients(): PatientBundleDto

    @Headers("Accept: application/fhir+json")
    @GET("Observation")
    suspend fun getObservations(
        @Query("subject") subject: String,
        @Query("_count") count: Int = 20,
        @Query("_summary") summary: String = "true",
        @Query("_sort") sort: String = "-date"
    ): ObservationBundleDto
}