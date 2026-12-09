package com.lolaspeak.lolaspeak.database.entity.speak.aicontent

//import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarNextPractice

data class AiGenerateGrammarSpeakingResponse(
    val available: Boolean,
    val exceededLimit: Boolean,
    val limit: Int,
    //    val data: GrammarNextPractice
)
