package com.lolaspeak.lolaspeak.services.remoteconfig.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class OnboardingSettings(
    val onboardingEpisodeID: String,
    val permissionsWizardID: String,
    val prepareReviewWizardID: String,
    val reviewEpisodeID: String,
    val startPracticeWizardID: String,
    val timeToSeek: Int
)
