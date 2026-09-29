package com.lolaspeak.lolaspeak.networking.model.words.practice

import com.google.gson.annotations.SerializedName

data class WordsPracticeItemData(
    @SerializedName("correct_id")
    val correctId: Int,
    val options: List<WordsPracticeItemOption>,
    val sentence: String?,
    @SerializedName("sentence2")
    val sentence2: String? = "",         // added from api manually
    val translation: String?,
    val audio: String?,
    val word: String?,
    val task: String?,
)
