package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.Int
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingItemProgress as FreeSpeakingItemProgressModel
@Entity("free_speaking_item_progress")
data class FreeSpeakingItemProgress(
    @PrimaryKey
    val itemId: Int,
    val goalsPassed: Int,
    val quality: Float,
    val completed: Boolean,
    val wordsSpoken: Int?,          // added for progress response
    val averageLevel: String?,
    val nativeness: Float?
) {
    fun toModel() = FreeSpeakingItemProgressModel (
        goalsPassed = goalsPassed,
        quality = quality,
        completed = completed,
        averageLevel = averageLevel,
        nativeness = nativeness,
    )
}
