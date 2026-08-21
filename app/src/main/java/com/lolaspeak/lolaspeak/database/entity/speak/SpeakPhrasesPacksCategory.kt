package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakPhrasesPacksCategory as SpeakPhrasesPacksCategoryModel

@Entity(tableName = "speak_phrases_packs_category")
data class SpeakPhrasesPacksCategory(
    @PrimaryKey
    val id: Int,
    val title: String,
    val cover: String?,
    val position: Int  //  added for order categories
) {
    fun toModel(): SpeakPhrasesPacksCategoryModel {
        return SpeakPhrasesPacksCategoryModel(
            id = id,
            title = title,
            cover = cover
        )
    }
}
