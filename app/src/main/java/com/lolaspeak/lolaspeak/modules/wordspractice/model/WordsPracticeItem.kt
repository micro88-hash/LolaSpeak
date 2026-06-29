package com.lolaspeak.lolaspeak.modules.wordspractice.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import kotlin.NoWhenBranchMatchedException
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function1
data class WordsPracticeItem(
    val data: WordsPracticeItemData,
    val id: Int,
    val kind: WordsPracticeItemKind,
    val translationsEnabled: Boolean
)
