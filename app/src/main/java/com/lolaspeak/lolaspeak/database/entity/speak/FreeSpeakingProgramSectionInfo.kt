package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "free_speaking_program_section_info")
data class FreeSpeakingProgramSectionInfo(
    @PrimaryKey
    val id: Int,
    val name: String,
    val image: String?,
    val smallImage: String?,
)