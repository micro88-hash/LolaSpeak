package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
data class GrammarExercise(
    val id: Int,
    val started: Boolean,
    val state: GrammarExerciseState,
    val type: GrammarExerciseType
)
