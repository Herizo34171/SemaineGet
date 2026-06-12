package com.get.semaine.data.model

data class Event(
    val id: Int = 0,
    val title: String,
    val day: String,
    val startTime: String,
    val endTime: String,
    val location: String,
    val description: String,
    val imageUrl: String = "",
    val participants: List<Participant> = emptyList()
)