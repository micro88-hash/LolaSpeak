package com.lolaspeak.lolaspeak.services.remoteconfig.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class VideoPracticeWizardSpeedSettings(
    val countOfPossibleShows: Int,
    val phrasesCountToShowWizardAfter: Int,
    val wordsCountInPhraseToCountIt: Int
)
