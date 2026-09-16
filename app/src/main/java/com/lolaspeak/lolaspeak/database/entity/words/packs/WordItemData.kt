package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.lolaspeak.lolaspeak.database.entity.words.WordsConverters

//This data will use in all words relation response. Created new field to save words.
//
@Entity(tableName = "word_item_data")
@TypeConverters(WordsConverters::class)
data class WordItemData(
    @PrimaryKey
    val id: Int,
    val word: String,
    val translation: String? = "",
    val audio: String? = "",
    val transcription: String? = "",            // this field is not useful in other response.
    val description: List<String>? = emptyList(),   // this field is not useful in other response.
)