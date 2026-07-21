package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.ColumnInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarNextPractice

data class WordsPracticeDataResponse(
    val data: List<WordsPracticeItem>,
    @ColumnInfo("next_practice")
    val nextPractice: GrammarNextPractice?,
    @ColumnInfo("repeat_data")
    val repeatData: List<WordsPracticeItem>?,
    @ColumnInfo("theory_id")
    val theoryId: Int?,
    @ColumnInfo("speakable_total_in_progress")
    val wordsInProgressTotal: Int,
    @ColumnInfo("speakable_total_completed")
    val wordsLearnedTotal: Int
)
