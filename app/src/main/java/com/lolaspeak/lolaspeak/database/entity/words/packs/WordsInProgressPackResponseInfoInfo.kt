package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_in_progress_pack_response_info_info")
class WordsInProgressPackResponseInfoInfo (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val successTrainCount: Int,
    val secondsNextPractice: Long,
    val practiceAvailable: Boolean
)