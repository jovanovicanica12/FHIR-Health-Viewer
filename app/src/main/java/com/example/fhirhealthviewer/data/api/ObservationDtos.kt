package com.example.fhirhealthviewer.data.api

data class ObservationBundleDto(
    val entry: List<ObservationEntryDto>? = null
)

data class ObservationEntryDto(
    val resource: ObservationDto? = null
)

data class ObservationDto(
    val id: String? = null,
    val status: String? = null,
    val code: CodeableConceptDto? = null,
    val effectiveDateTime: String? = null,
    val issued: String? = null,
    val valueQuantity: QuantityDto? = null,
    val valueString: String? = null
)

data class CodeableConceptDto(
    val text: String? = null
)

data class QuantityDto(
    val value: Double? = null,
    val unit: String? = null
)