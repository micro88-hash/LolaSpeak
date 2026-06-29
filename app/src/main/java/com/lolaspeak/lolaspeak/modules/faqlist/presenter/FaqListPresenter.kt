package com.lolaspeak.lolaspeak.modules.faqlist.presenter

import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import java.lang.ref.WeakReference
import java.util.List
class FaqListPresenter : FaqListPresenterInput {
    private var xi: ,
    fun FaqListPresenter(activity: WeakReference<FaqListActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.close()
    }
    fun presentLoaderState(visible: Boolean): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.displayLoaderState(visible)
    }
    fun presentSendButtonState(enabled: Boolean): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.displaySendButtonState(enabled)
    }
    fun presentFaqItems(items: List<FaqItem>): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.displayFaqItems(items)
    }
    fun presentFaqItem(item: FaqItem): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.displayFaqItem(item)
    }
    fun presentGratitudeBanner(): Unit {
        val faqListActivityInput: FaqListActivityInput = activity.get()
        if (faqListActivityInput != null) {
        faqListActivityInput.displayGratitudeBanner()
    }
}
