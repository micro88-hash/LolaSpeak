package com.lolaspeak.lolaspeak.database.entity.words.packs

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "sentence_item_data",
    indices = [
        Index(
            value = ["sentence2", "wordPackId"],
            unique = true
        ),
        Index("wordPackId")
    ]
)
data class SentenceItemData(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val wordPackId: Int,
    val sentence: String? = "",
    val sentence2: String? = "",
    val translation: String? = "",
    val audio: String? = ""
)