package com.lolaspeak.lolaspeak.modules.readingchatreward.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import java.io.Serializable
import java.lang.ref.WeakReference
class ReadingChatRewardRouter : ReadingChatRewardRouterInput {
    private var xi: ,
    fun ReadingChatRewardRouter(activity: WeakReference<ReadingChatRewardActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val readingChatRewardActivity: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity != null) {
        readingChatRewardActivity.finish()
    }
    fun closeAndTryAgain(): Unit {
        val intent: Intent = Intent()
        intent.putExtra("TRY_AGAIN_EXTRA", true)
        val readingChatRewardActivity: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity != null) {
        readingChatRewardActivity.setResult(-1, intent)
        val readingChatRewardActivity2: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity2 != null) {
        readingChatRewardActivity2.finish()
    }
    fun closeRepeatWithGuidedSpeaking(): Unit {
        val intent: Intent = Intent()
        intent.putExtra(ReadingChatRewardActivity.TRY_GUIDED_EXTRA, true)
        val readingChatRewardActivity: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity != null) {
        readingChatRewardActivity.setResult(-1, intent)
        val readingChatRewardActivity2: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity2 != null) {
        readingChatRewardActivity2.finish()
    }
    fun openFeedbackScreen(launcher: ActivityResultLauncher<Intent>, rate: Int, itemId: Int, containerId: Integer, feedbackKind: FeedbackKind, reasons: Array<UserComplaintReason>): Unit {
        val readingChatRewardActivity: ReadingChatRewardActivity = activity.get()
        if (readingChatRewardActivity != null) {
        val intent: Intent = Intent(readingChatRewardActivity, (Class<?>) UniversalFeedbackActivity.class)
        intent.putExtra(UniversalFeedbackActivity.RATE_EXTRA, rate)
        intent.putExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, itemId)
        intent.putExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA, feedbackKind)
        intent.putExtra(UniversalFeedbackActivity.REASONS_EXTRA, (Serializable) reasons)
        if (containerId != null) {
        intent.putExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, containerId.intValue())
        launcher.launch(intent)
    }
}
