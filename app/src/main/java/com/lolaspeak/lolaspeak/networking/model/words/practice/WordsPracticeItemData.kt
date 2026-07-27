package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName

data class WordsPracticeItemData(
    val audio: String?,
    @SerializedName("correct_id")
    val correctId: Int,
    val options: List<WordsPracticeItemOption>,
    val sentence: String?,
    val task: String?,
    val translation: String?,
    val word: String?
)
