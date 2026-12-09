package com.lolaspeak.lolaspeak.database.entity.words.main

import androidx.room.Embedded
import androidx.room.Relation

data class WordsDataResponse(
    @Embedded
    val wordsDataResponse: WordsDataResponseInfo,

    @Relation(
        entity = WordsOffsetInfo::class,
        parentColumn = "id",
        entityColumn = "wordsPackId"
    )
    val offsets: List<WordsOffsetInfo> = emptyList(),

    @Relation(
        entity = WordsCategoryInfo::class,
        parentColumn = "id",
        entityColumn = "packId"
    )
    val categories: List<WordsCategory> = emptyList(),

    @Relation(
        entity = WordsAchievementInfo::class,
        parentColumn = "id",
        entityColumn = "packId"
    )
    val achievements: List<WordsAchievementInfo> = emptyList(),

    @Relation(
        entity = WordsUserPackInfoInfo::class,
        parentColumn = "id",
        entityColumn = "packId"
    )
    val userPacks: List<WordsUserPackInfo> = emptyList(),

    @Relation(
        entity = WordsFavoritesPackProgressInfo::class,
        parentColumn = "id",
        entityColumn = "wordsPackId"
    )
    val favoritesPackProgress: WordsFavoritesPackProgressInfo? = null
)
