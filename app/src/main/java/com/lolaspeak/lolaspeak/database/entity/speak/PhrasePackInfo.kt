package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack as PhrasePackModel

@Entity(tableName = "phrase_pack_info")
data class PhrasePackInfo(
    @PrimaryKey
    val id: Int,
    val title: String,
    val description: String?,
    val cover: String?,
    val level: String,
)
