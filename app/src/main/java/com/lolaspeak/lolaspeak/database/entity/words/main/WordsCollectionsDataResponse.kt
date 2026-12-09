package com.lolaspeak.lolaspeak.database.entity.words.main


data class WordsCollectionsDataResponse(
    val categories: List<WordsCategory>,
    val userPacks: List<WordsUserPackInfo>,
)
