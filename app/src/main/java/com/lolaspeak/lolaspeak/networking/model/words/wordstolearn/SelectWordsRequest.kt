package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.google.gson.annotations.SerializedName

data class SelectWordsRequest(
    val words: List<WordSelectionAnswer>,
    @SerializedName("prepare_batch")
    val prepareBatch: Boolean
)
