package com.lolaspeak.lolaspeak.networking.model.words.main

import com.google.gson.annotations.SerializedName

data class WordsCategory(
    val id: Int,
    val title: String,
    val position: Int,
    val translation: String,
    @SerializedName("available_for_free")
    val availableForFree: Boolean,
    val packs: List<WordsBuildInPack>
)
