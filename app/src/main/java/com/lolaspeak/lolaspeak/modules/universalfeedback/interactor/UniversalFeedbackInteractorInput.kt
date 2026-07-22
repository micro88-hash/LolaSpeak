package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem

interface UniversalFeedbackInteractorInput {

    fun close()
    fun initialize()
    fun reasonSelected(model: UserComplaintReasonItem)
    fun reasonTextChanged(text: String)
    fun sendFeedback()
}
