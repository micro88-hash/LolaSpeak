package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingCategory

@Entity(
    tableName = "free_speaking_category_info",
    indices = [Index("position")]
)
data class FreeSpeakingCategoryInfo(
    @PrimaryKey
    val id: Int,
    val name: String,
    val position: Int,
    val image: String?,
    val smallImage: String?,
) {
    companion object {
        fun fromModel(category: FreeSpeakingCategory) = FreeSpeakingCategoryInfo(
            id = category.id,
            name = category.name,
            position = category.position,  // TODO: i think we have to change this value depend on user's favorite topic
            image = category.image,
            smallImage = category.smallImage
        )
    }
}
