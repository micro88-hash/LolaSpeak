package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingProgramItem as FreeSpeakingProgramItemModel
import com.lolaspeak.lolaspeak.networking.model.speak.FreeSpeakingTopicItem as FreeSpeakingTopicItemModel

@Entity("free_speaking_item_info")
data class FreeSpeakingItemInfo(
    @PrimaryKey
    val id: Int,
    val image: String?,
    val smallImage: String?,
    val smallestImage: String?,
    val description: String?,
    val maxUsersPhraseCount: Int?,
    val goalsCount: Int,
    val voiceType: String? = null      // added from details
)

fun FreeSpeakingProgramItemModel.toEntity(): FreeSpeakingItemInfo {
    return FreeSpeakingItemInfo(
        id = id,
        image = image,
        smallImage = smallImage,
        smallestImage = smallestImage,
        description = description,
        maxUsersPhraseCount = maxUsersPhraseCount,
        goalsCount = goalsCount,
    )
}

fun FreeSpeakingTopicItemModel.toEntity(): FreeSpeakingItemInfo {
    return FreeSpeakingItemInfo(
        id = id,
        image = image,
        smallImage = smallImage,
        smallestImage = smallestImage,
        description = description,
        maxUsersPhraseCount = maxUsersPhraseCount,
        goalsCount = goalsCount,
    )
}
