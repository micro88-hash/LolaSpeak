package com.lolaspeak.lolaspeak.database.entity.speak


data class PhrasePacksResponse(
    val phrasePacks: List<PhrasePack>,
    val phrasesPacksCategories: List<SpeakPhrasesPacksCategory>
)
