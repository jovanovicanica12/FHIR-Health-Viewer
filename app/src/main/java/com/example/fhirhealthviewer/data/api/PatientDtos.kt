package com.example.fhirhealthviewer.data.api

data class PatientBundleDto(
    val entry: List<EntryDto>? = null
)

data class EntryDto(
    val resource: PatientDto? = null
)

data class PatientDto(
    val id: String? = null,
    val birthDate: String? = null,
    val name: List<HumanNameDto>? = null
)

data class HumanNameDto(
    val given: List<String>? = null,
    val family: String? = null
)