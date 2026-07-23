package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor

import android.os.Build
import com.lolaspeak.lolaspeak.BuildConfig
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
import com.lolaspeak.lolaspeak.networking.model.feedbacks.UniversalFeedbackRequestData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch

class UniversalFeedbackInteractor(
    private val presenter: UniversalFeedbackPresenterInput,
    private val networking: UniversalFeedbackNetworkingInput,
    private val rate: Int,
    private val itemId: Int,
    private val containerId: Int?,
    private val feedbackKind: FeedbackKind,
    reasons: List<UserComplaintReason>
) : UniversalFeedbackInteractorInput, CoroutineScope by MainScope() {

    private var userComplaintReasons: List<UserComplaintReasonItem> =
        reasons.map { UserComplaintReasonItem(it, false) }
    private var reasonText: String = ""

    override fun initialize() {
        if (userComplaintReasons.isNotEmpty()) {
            presenter.presentUserComplaintReasons(userComplaintReasons)
            return
        }
        presenter.presentNoComplaintReasons()
    }

    override fun reasonSelected(model: UserComplaintReasonItem) {
        userComplaintReasons = userComplaintReasons.toList().map { it.copy() }
        userComplaintReasons.find { it.reason == model.reason }?.isSelected = !model.isSelected
        presenter.presentUserComplaintReasons(userComplaintReasons)
        checkContinueButton()
    }

    override fun reasonTextChanged(text: String) {
        reasonText = text
        checkContinueButton()
    }

    override fun sendFeedback() {
        launch(Dispatchers.IO) {
            val selectedReasons = userComplaintReasons
                .filter { it.isSelected }
                .map { it.reason.toString() }
            val feedbackData = UniversalFeedbackRequestData(
                reasons = selectedReasons,
                text = reasonText,
                rate = rate,
                itemId = itemId,
                containerId = containerId,
                osVersion = Build.VERSION.RELEASE,
                appVersion = BuildConfig.VERSION_NAME,
                deviceModel = "${Build.MANUFACTURER} ${Build.MODEL}",
                kind = feedbackKind.toString()
            )
            networking.sendFeedback(feedbackData)
        }
        presenter.presentActivityResult()
        close()
    }

    private fun checkContinueButton() {
        val enabled = reasonText.trim().isNotEmpty() ||
            userComplaintReasons.any { it.isSelected }
        presenter.presentContinueButtonState(enabled)
    }

    override fun close() {
        presenter.close()
    }
}
