package com.example.fhirhealthviewer.data.model

data class Observation(
    val id: String,
    val title: String,
    val valueText: String,
    val date: String?
)