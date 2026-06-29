package com.lolaspeak.lolaspeak.modules.universalfeedback.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.lang.ref.WeakReference
import java.util.List
class UniversalFeedbackPresenter : UniversalFeedbackPresenterInput {
    private var xi: ,
    fun UniversalFeedbackPresenter(activity: WeakReference<UniversalFeedbackActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val universalFeedbackActivityInput: UniversalFeedbackActivityInput = activity.get()
        if (universalFeedbackActivityInput != null) {
        universalFeedbackActivityInput.close()
    }
    fun presentUserComplaintReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val universalFeedbackActivityInput: UniversalFeedbackActivityInput = activity.get()
        if (universalFeedbackActivityInput != null) {
        universalFeedbackActivityInput.displayUserComplaintReasons(reasons)
    }
    fun presentNoComplaintReasons(): Unit {
        val universalFeedbackActivityInput: UniversalFeedbackActivityInput = activity.get()
        if (universalFeedbackActivityInput != null) {
        universalFeedbackActivityInput.displayNoComplaintReasons()
    }
    fun presentContinueButtonState(enabled: Boolean): Unit {
        val universalFeedbackActivityInput: UniversalFeedbackActivityInput = activity.get()
        if (universalFeedbackActivityInput != null) {
        universalFeedbackActivityInput.displayContinueButtonState(enabled)
    }
    fun presentActivityResult(): Unit {
        val universalFeedbackActivityInput: UniversalFeedbackActivityInput = activity.get()
        if (universalFeedbackActivityInput != null) {
        universalFeedbackActivityInput.displayActivityResult()
    }
}
