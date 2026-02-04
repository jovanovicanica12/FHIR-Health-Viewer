package com.example.fhirhealthviewer.data.model

import com.example.fhirhealthviewer.data.api.PatientDto

fun PatientDto.toDomain(): Patient {
    val firstName = name?.firstOrNull()?.given?.firstOrNull().orEmpty()
    val lastName = name?.firstOrNull()?.family.orEmpty()

    val full = listOf(firstName, lastName)
        .filter { it.isNotBlank() }
        .joinToString(" ")
        .ifBlank { "Unknown patient" }

    return Patient(
        id = id ?: "N/A",
        fullName = full,
        birthDate = birthDate
    )
}