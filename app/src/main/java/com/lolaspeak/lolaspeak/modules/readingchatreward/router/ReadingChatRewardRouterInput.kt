package com.lolaspeak.lolaspeak.modules.readingchatreward.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
interface ReadingChatRewardRouterInput {

    fun close(): Unit
    fun closeAndTryAgain(): Unit
    fun closeRepeatWithGuidedSpeaking(): Unit
    fun openFeedbackScreen(launcher: ActivityResultLauncher<Intent>, rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit
}
