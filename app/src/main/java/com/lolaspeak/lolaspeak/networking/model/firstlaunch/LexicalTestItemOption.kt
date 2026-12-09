package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class LexicalTestItemOption(
    val id: Int,
    val word: String?,
    val image: String?,
    @SerializedName("is_correct")
    val isCorrect: Boolean?,
    @SerializedName("correct_position")
    val correctPosition: Int?
)
