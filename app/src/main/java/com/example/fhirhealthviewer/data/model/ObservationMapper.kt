package com.example.fhirhealthviewer.data.model

import com.example.fhirhealthviewer.data.api.ObservationDto

fun ObservationDto.toDomain(): Observation {
    val title = code?.text?.takeIf { it.isNotBlank() } ?: "Observation"

    val valueText = when {
        valueQuantity?.value != null -> {
            val unit = valueQuantity?.unit?.orEmpty()
            "${valueQuantity?.value} ${unit}".trim()
        }
        !valueString.isNullOrBlank() -> valueString
        else -> "N/A"
    }

    val date = effectiveDateTime ?: issued

    return Observation(
        id = id ?: "N/A",
        title = title,
        valueText = valueText,
        date = date
    )
}