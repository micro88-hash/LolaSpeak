package com.lolaspeak.lolaspeak.networking.model.words.packs

import com.google.gson.annotations.SerializedName

data class WordsInProgressPackResponse(
    @SerializedName("in_progress")
    val inProgress: List<WordsProgressPackItem>,
    @SerializedName("success_train_count")
    val successTrainCount: Int,
    @SerializedName("seconds_next_practice")
    val secondsNextPractice: Long,
    @SerializedName("practice_available")
    val practiceAvailable: Boolean
)
