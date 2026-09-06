package com.lolaspeak.lolaspeak.database.entity.journey_v4

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneySectionsItemProgress

@Entity(tableName = "journey_sections_item_info_progress")
data class JourneySectionsItemInfoProgress(
    @PrimaryKey
    val id: Int,
    val total: Int,
    val completed: Int,
    val isCompleted: Boolean
)

fun JourneySectionsItemInfoProgress.toJourneySectionsItemInfoProgressModel() =
    JourneySectionsItemProgress(
        total = total,
        completed = completed,
        isCompleted = isCompleted
    )
