package com.lolaspeak.lolaspeak.networking.model.words.wordstolearn

import com.facebook.appevents.iap.InAppPurchaseConstants
import java.util.List
data class VocabularyTestDataResponse(
    val advanced: List<VocabularyTestWord>,
    val beginner: List<VocabularyTestWord>,
    val intermediate: List<VocabularyTestWord>
)
