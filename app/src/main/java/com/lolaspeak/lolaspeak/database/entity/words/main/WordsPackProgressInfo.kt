package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_pack_progress_info")
data class WordsPackProgressInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,            // added for relation same as WordsBuildInPackInfoInfo's id
    val packId: Int,
    val total: Int,
    val completed: Int,
    val inProgress: Int
)
