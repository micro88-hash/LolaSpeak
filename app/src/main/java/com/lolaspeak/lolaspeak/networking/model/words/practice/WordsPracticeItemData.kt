package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName

data class WordsPracticeItemData(
    @SerializedName("correct_id")
    val correctId: Int,
    val options: List<WordsPracticeItemOption>,
    val sentence: String?,
    val translation: String?,
    val audio: String?,
    val word: String?,
    val task: String?,
)
