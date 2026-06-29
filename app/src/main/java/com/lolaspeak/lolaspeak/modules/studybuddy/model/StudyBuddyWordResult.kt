package com.lolaspeak.lolaspeak.modules.studybuddy.model

import com.facebook.appevents.iap.InAppPurchaseConstants
data class StudyBuddyWordResult(
    val answerId: Int,
    val answerText: String,
    val hintViewed: Boolean,
    val isCorrect: Boolean,
    val numberOfAttempts: Int,
    val originalWordId: Int
)
