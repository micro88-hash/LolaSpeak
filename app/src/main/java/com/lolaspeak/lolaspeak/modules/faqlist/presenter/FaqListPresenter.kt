package com.lolaspeak.lolaspeak.modules.faqlist.presenter

import com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import java.lang.ref.WeakReference

class FaqListPresenter(
    private val activity: WeakReference<FaqListActivityInput>
) : FaqListPresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentLoaderState(visible: Boolean) {
        activity.get()?.displayLoaderState(visible)
    }

    override fun presentSendButtonState(enabled: Boolean) {
        activity.get()?.displaySendButtonState(enabled)
    }

    override fun presentFaqItems(items: List<FaqItem>) {
        activity.get()?.displayFaqItems(items)
    }

    override fun presentFaqItem(item: FaqItem) {
        activity.get()?.displayFaqItem(item)
    }

    override fun presentGratitudeBanner() {
        activity.get()?.displayGratitudeBanner()
    }
}
