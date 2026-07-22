package com.lolaspeak.lolaspeak.services.grammardetails.model

data class GrammarDetailsItem(
    val explanations: String,
    val corrections: List<Correction>
) {
    data class Correction(
        val correct: String,
        val wrong: String
    )
}
