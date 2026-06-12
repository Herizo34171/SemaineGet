package com.get.semaine.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val day: String,
    val startTime: String,
    val endTime: String,
    val location: String,
    val description: String,
    val imageUrl: String = ""
)