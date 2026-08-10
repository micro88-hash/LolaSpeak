package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class GrammarTestItem(
    val id: Int,
    val type: GrammarTestItemType,
    val question: String,
    val options: List<GrammarTestItemOption>,
    @SerializedName("correct_answer")
    val correctAnswer: String
)
