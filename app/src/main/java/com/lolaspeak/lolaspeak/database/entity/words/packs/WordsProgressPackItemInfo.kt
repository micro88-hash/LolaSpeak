package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.lolaspeak.lolaspeak.database.entity.words.WordsConverters

@Entity(
    tableName = "words_progress_pack_item_info",
    indices = [Index("progressPackId")]
)
@TypeConverters(WordsConverters::class)
data class WordsProgressPackItemInfo(
    @PrimaryKey
    val id: Int,
    val progressPackId: Int,
    val word: String,
    val trainTotal: Int,
    val mistakeTotal: Int,
    val completed: Boolean,
    val translation: String,
    val transcription: String,
    val voiceOver: String? = "",
    val description: List<String>? = emptyList()
)
