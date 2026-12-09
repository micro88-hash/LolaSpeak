package com.lolaspeak.lolaspeak.networking.model.grammar

import com.google.gson.annotations.SerializedName


data class GrammarTopic(
    val id: Int,
    val name: String,
    @SerializedName("cefr_level")
    val cefrLevel: Int,          // added from api
    val position: Int,           // added from api
    val published: Boolean,      // added from api
    val locked: Boolean,
    val items: List<GrammarExercise>,
    val total: Int,
    val completed: Int
)
