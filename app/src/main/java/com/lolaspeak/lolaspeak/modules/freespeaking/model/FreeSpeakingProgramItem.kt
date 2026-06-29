package com.lolaspeak.lolaspeak.modules.freespeaking.model

import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
data class FreeSpeakingProgramItem(
    val completed: Boolean,
    val description: String,
    val goalsCount: Int,
    val goalsPassed: Int,
    val id: Int,
    val image: String,
    val state: FreeSpeakingProgramItemState
)
