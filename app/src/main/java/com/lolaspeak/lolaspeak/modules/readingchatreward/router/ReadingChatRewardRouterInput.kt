package com.lolaspeak.lolaspeak.modules.readingchatreward.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason

interface ReadingChatRewardRouterInput {

    fun close()
    fun closeAndTryAgain()
    fun closeRepeatWithGuidedSpeaking()
    fun openFeedbackScreen(
        launcher: ActivityResultLauncher<Intent>,
        rate: Int,
        itemId: Int,
        containerId: Int?,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>
    )
}
