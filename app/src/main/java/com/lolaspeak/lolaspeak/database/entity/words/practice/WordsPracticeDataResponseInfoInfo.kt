package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_practice_data_response_info_info")
data class WordsPracticeDataResponseInfoInfo(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int,
//    val nextPractice: GrammarNextPractice?,
    val theoryId: Int? = -1
)