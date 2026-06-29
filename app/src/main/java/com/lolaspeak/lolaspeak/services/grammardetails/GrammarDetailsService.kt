package com.lolaspeak.lolaspeak.services.grammardetails

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem
import java.util.LinkedHashMap
import java.util.List
import java.util.Map
import kotlin.coroutines.Continuation
import kotlinx.coroutines.CoroutineScopeKt
data class GrammarDetailsService(
    @SerializedName("assignment_text")
    val assignmentText: String,
    val language: String,
    val sentence: String,
    val targetSentence: String,
    val task: String
)
