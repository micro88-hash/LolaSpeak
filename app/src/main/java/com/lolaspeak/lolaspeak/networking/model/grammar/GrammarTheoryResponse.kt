package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName

data class GrammarTheoryResponse(
    val id: Int,
    val data: String,
    @SerializedName("next_practice")
    val nextPractice: GrammarNextPractice?
)
