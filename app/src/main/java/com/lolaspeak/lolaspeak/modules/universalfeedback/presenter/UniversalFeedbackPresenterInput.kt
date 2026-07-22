package com.lolaspeak.lolaspeak.modules.universalfeedback.presenter

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface UniversalFeedbackPresenterInput {

    fun close()
    fun presentUserComplaintReasons(reasons: List<UserComplaintReasonItem>)
    fun presentNoComplaintReasons()
    fun presentContinueButtonState(enabled: Boolean)
    fun presentActivityResult()
}
