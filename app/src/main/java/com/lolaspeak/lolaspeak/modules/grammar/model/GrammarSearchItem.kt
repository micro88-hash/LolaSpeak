package com.lolaspeak.lolaspeak.modules.grammar.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class GrammarSearchItem(
    val levelId: Int,
    val levelName: String,
    val topic: GrammarTopic
)
