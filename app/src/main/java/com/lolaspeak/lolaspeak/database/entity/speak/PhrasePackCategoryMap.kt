package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity( tableName = "phrase_pack_category_map")
data class PhrasePackCategoryMap(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val packId: Int,
    val categoryId: Int
)
