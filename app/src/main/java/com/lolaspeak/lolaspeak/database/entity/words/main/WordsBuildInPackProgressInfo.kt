package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_build_in_pack_progress_info")
data class WordsBuildInPackProgressInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val wordsBuildInPackInfoId: Int, // added for relation
    val total: Int,
    val completed: Int,
    val inProgress: Int
)
