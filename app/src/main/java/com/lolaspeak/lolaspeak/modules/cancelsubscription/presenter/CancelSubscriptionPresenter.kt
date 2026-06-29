package com.lolaspeak.lolaspeak.modules.cancelsubscription.presenter

import com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import java.lang.ref.WeakReference
import java.util.List
class CancelSubscriptionPresenter : CancelSubscriptionPresenterInput {
    private var xi: ,
    fun CancelSubscriptionPresenter(activity: WeakReference<CancelSubscriptionActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.close()
    }
    fun presentCancellationReasons(reasons: List<UserComplaintReasonItem>): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayCancellationReasons(reasons)
    }
    fun presentContinueButtonState(enabled: Boolean): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayContinueButtonState(enabled)
    }
    fun presentConfirmationAlert(): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayConfirmationAlert()
    }
    fun presentStoreInstructions(): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayStoreInstructions()
    }
    fun presentWebInstructions(): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayWebInstructions()
    }
    fun presentGooglePlayStartScreen(): Unit {
        val cancelSubscriptionActivityInput: CancelSubscriptionActivityInput = activity.get()
        if (cancelSubscriptionActivityInput != null) {
        cancelSubscriptionActivityInput.displayGooglePlayStartScreen()
    }
}
