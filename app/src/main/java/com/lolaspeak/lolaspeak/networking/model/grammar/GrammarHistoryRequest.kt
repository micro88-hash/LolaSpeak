package com.lolaspeak.lolaspeak.networking.model.grammar

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.gson.annotations.SerializedName
data class GrammarHistoryRequest(
    @SerializedName("grammar_program")
    val grammarProgram: Int,
    @SerializedName(FirebaseAnalytics.Param.ITEM_ID)
    val itemId: Int,
    @SerializedName("item_type")
    val itemType: GrammarExerciseType
)
