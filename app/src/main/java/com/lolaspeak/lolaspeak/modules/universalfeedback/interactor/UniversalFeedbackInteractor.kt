package com.lolaspeak.lolaspeak.modules.universalfeedback.interactor

import com.lolaspeak.lolaspeak.modules.universalfeedback.model.FeedbackKind
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReason
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem
import com.lolaspeak.lolaspeak.modules.universalfeedback.networking.UniversalFeedbackNetworkingInput
import com.lolaspeak.lolaspeak.modules.universalfeedback.presenter.UniversalFeedbackPresenterInput
import java.util.ArrayList
import java.util.Collection
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class UniversalFeedbackInteractor : UniversalFeedbackInteractorInput, CoroutineScope {
    private var xi: ,
    private val containerId: Integer
    private val feedbackKind: FeedbackKind
    private val itemId: Int
    private val networking: UniversalFeedbackNetworkingInput
    private val presenter: UniversalFeedbackPresenterInput
    private val rate: Int
    private var reasonText: String
    private var userComplaintReasons: List<UserComplaintReasonItem>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun UniversalFeedbackInteractor(presenter: UniversalFeedbackPresenterInput, networking: UniversalFeedbackNetworkingInput, i: Int, i2: Int, num: Integer, feedbackKind: FeedbackKind, reasons: List<UserComplaintReason>): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        rate = i
        itemId = i2
        containerId = num
        feedbackKind = feedbackKind
        List<? extends UserComplaintReason> list = reasons
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        arrayList.add(UserComplaintReasonItem((UserComplaintReason) it.next(), false))
        userComplaintReasons = arrayList
        reasonText = ""
    }
    fun initialize(): Unit {
        if (!userComplaintReasons.isEmpty()) {
        presenter.presentUserComplaintReasons(userComplaintReasons)
        } else {
        presenter.presentNoComplaintReasons()
    }
    fun reasonSelected(model: UserComplaintReasonItem): Unit {
        Object obj
        val list: List = toList(userComplaintReasons)
        val arrayList: ArrayList = ArrayList(collectionSizeOrDefault(list, 10))
        val it: Iterator = list.iterator()
        while (true) {
        obj = null
        if (!it.hasNext()) {
        break
        } else {
        arrayList.add(UserComplaintReasonItem.copy$default((UserComplaintReasonItem) it.next(), null, false, 3, null))
        val arrayList2: ArrayList = arrayList
        userComplaintReasons = arrayList2
        val it2: Iterator = arrayList2.iterator()
        while (true) {
        if (!it2.hasNext()) {
        break
        val next: Any = it2.next()
        if (((UserComplaintReasonItem) next).getReason() == model.getReason()) {
        obj = next
        break
        val userComplaintReasonItem: UserComplaintReasonItem = (UserComplaintReasonItem) obj
        if (userComplaintReasonItem != null) {
        userComplaintReasonItem.setSelected(!model.isSelected())
        presenter.presentUserComplaintReasons(userComplaintReasons)
        checkContinueButton()
    }
    fun reasonTextChanged(text: String): Unit {
        reasonText = text
        checkContinueButton()
    }
    fun sendFeedback(): Unit {
        launch(this, Dispatchers.getIO(), null, UniversalFeedbackInteractor$sendFeedback$1(this, null), 2, null)
        presenter.presentActivityResult()
        close()
    }
    fun checkContinueButton(): Unit {
        boolean z
        if (trim((CharSequence) reasonText).toString().length() <= 0) {
        val list: List<UserComplaintReasonItem> = userComplaintReasons
        if (!(list instanceof Collection) || !list.isEmpty()) {
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        if (((UserComplaintReasonItem) it.next()).isSelected()) {
        z = false
        presenter.presentContinueButtonState(z)
        z = true
        presenter.presentContinueButtonState(z)
    }
    fun close(): Unit {
        presenter.close()
    }
}
