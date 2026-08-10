package com.lolaspeak.lolaspeak.database.entity.words.practice

//import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarNextPractice

data class WordsPracticeDataResponse(
    val data: List<WordsPracticeItem>,
    val repeatData: List<WordsPracticeItem>?,
    val wordsInProgressTotal: Int,
    val wordsLearnedTotal: Int,
    //    val nextPractice: GrammarNextPractice?,
    val theoryId: Int?
)
