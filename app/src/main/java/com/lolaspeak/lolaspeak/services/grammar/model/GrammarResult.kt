package com.lolaspeak.lolaspeak.services.grammar.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.google.common.net.HttpHeaders
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import io.sentry.SentryEnvelopeItemHeader
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
data class GrammarResult(
    @SerializedName("corrected_sentence")
    val correctedSentence: String,
    val deletions: List<Deletion>,
    val equals: List<Equal>,
    @SerializedName("goal_completed")
    val goalCompleted: Boolean,
    @SerializedName("improved_sentence_list")
    val improvedSentenceList: List<String>,
    val inserts: List<Insert>,
    val nativeness: Nativeness,
    @SerializedName("recognized_sentence_list")
    val recognizedSentenceList: List<String>,
    val replaces: List<Replace>,
    val similarity: Float,
    val improved: Range,
    @SerializedName("recognized_insert_position")
    val recognizedInsertPosition: Int,
    val recognized: Range,
    val improved: Range,
    val recognized: Range,
    val improved: Range,
    val recognized: Range,
    val end: Int,
    val length: Int,
    val start: Int,
    val level: String,
    @SerializedName("native")
    val isNative: Boolean,
    @SerializedName("native_phrase")
    val nativePhrase: String,
    @SerializedName("user_phrase")
    val userPhrase: String
)
