package com.lolaspeak.lolaspeak.services.grammardetails.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class GrammarDetailsItem(
    val corrections: List<Correction>,
    val explanations: String,
    val correct: String,
    val wrong: String
)
