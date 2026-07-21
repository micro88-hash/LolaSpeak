package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.ColumnInfo

data class PhrasePacksResponse(
    @ColumnInfo("pronunciation")
    val phrasePacks: List<PhrasePack>,
    @ColumnInfo("phrases_packs_categories")
    val phrasesPacksCategories: List<SpeakPhrasesPacksCategory>
)
