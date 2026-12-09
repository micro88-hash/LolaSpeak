package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words_build_in_pack_progress_info")
data class WordsBuildInPackProgressInfo(
    @PrimaryKey
    val wordsBuildInPackInfoId: Int,
    val total: Int,
    val completed: Int,
    val inProgress: Int
)
