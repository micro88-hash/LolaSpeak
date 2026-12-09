package com.lolaspeak.lolaspeak.modules.readingchatreward.router

import android.app.Activity
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import java.lang.ref.WeakReference

class ReadingChatRewardRouter(
    private val activity: WeakReference<ReadingChatRewardActivity>
) : ReadingChatRewardRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun closeAndTryAgain() {
        val intent = Intent()
        intent.putExtra(ReadingChatRewardActivity.TRY_AGAIN_EXTRA, true)
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }

    override fun closeRepeatWithGuidedSpeaking() {
        val intent = Intent()
        intent.putExtra(ReadingChatRewardActivity.TRY_GUIDED_EXTRA, true)
        activity.get()?.setResult(Activity.RESULT_OK, intent)
        activity.get()?.finish()
    }

    override fun openFeedbackScreen(
        launcher: ActivityResultLauncher<Intent>,
        rate: Int,
        itemId: Int,
        containerId: Int?,
        feedbackKind: FeedbackKind,
        reasons: Array<UserComplaintReason>
    ) {
        val readingChatRewardActivity = activity.get() ?: return
        val intent = Intent(readingChatRewardActivity, UniversalFeedbackActivity::class.java)
        intent.putExtra(UniversalFeedbackActivity.RATE_EXTRA, rate)
        intent.putExtra(UniversalFeedbackActivity.ITEM_ID_EXTRA, itemId)
        intent.putExtra(UniversalFeedbackActivity.FEEDBACK_SOURCE_EXTRA, feedbackKind)
        intent.putExtra(UniversalFeedbackActivity.REASONS_EXTRA, reasons)
        if (containerId != null) {
            intent.putExtra(UniversalFeedbackActivity.CONTAINER_ID_EXTRA, containerId)
        }
        launcher.launch(intent)
    }
}
