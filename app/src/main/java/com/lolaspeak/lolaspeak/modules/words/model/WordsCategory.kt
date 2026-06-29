package com.lolaspeak.lolaspeak.modules.words.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class WordsCategory(
    val id: Int,
    val packs: List<WordsPack>,
    val title: String
)
