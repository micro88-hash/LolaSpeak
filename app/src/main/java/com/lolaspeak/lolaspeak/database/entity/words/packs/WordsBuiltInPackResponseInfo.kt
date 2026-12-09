package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "words_built_in_pack_response_info",
    indices = [Index(value = ["packId", "id"])]
)
data class WordsBuiltInPackResponseInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val packId: Int,
    val successTrainCount: Int,
    val secondsForNextPractice: Int? = 0,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)