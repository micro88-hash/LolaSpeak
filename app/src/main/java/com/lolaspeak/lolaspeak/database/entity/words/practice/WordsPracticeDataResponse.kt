package com.lolaspeak.lolaspeak.database.entity.words.practice

//import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarNextPractice

data class WordsPracticeDataResponse(
    val data: List<WordsPracticeItem>,
//    val nextPractice: GrammarNextPractice?,
    val repeatData: List<WordsPracticeItem>?,
    val theoryId: Int?,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int
)
