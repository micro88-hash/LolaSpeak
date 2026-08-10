package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

data class LexicalTestItem(
    val id: Int,
    val type: LexicalTestItemType,
    val title: String,
    val image: String?,
    val images: List<String>?,
    val word: String?,
    val options: List<LexicalTestItemOption>?,
    @SerializedName("is_positive")
    val isPositive: Boolean?
)
