package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarLevel(
    val id: Int,
    val name: String,
    @SerializedName("last_program")
    val lastProgram: Int?,
    val data: List<GrammarTopic>,
    val total: Int,
    val completed: Int
)
