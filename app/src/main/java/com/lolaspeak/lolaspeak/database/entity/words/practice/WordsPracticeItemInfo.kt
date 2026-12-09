package com.lolaspeak.lolaspeak.database.entity.words.practice

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind

@Entity(tableName = "words_practice_item_info")
data class WordsPracticeItemInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String? = "",   // added from api
    /**
     * kind of [WordsPracticeItemKind]:
     *    "TRANSLATE_SINGLE_CHOICE"
     *    "LISTEN_SINGLE_CHOICE"
     *    "FILL_IN_BLANKS"
     *    "TRANSLATE_PUZZLE"
     *    "LISTEN_PUZZLE"
     *    "TRANSLATE_PAIRS"
     *    "LISTEN_PAIRS"
     *    "READ_SPEAK"
     *    "TRANSLATE_SPEAK"
     * */
    val type: String,
    val wordsPracticeDataId: Int
)