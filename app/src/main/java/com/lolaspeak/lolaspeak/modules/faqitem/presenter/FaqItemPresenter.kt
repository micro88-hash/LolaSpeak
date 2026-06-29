package com.lolaspeak.lolaspeak.modules.faqitem.presenter

import com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivityInput
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
import java.lang.ref.WeakReference
class FaqItemPresenter : FaqItemPresenterInput {
    private var xi: ,
    fun FaqItemPresenter(activity: WeakReference<FaqItemActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val faqItemActivityInput: FaqItemActivityInput = activity.get()
        if (faqItemActivityInput != null) {
        faqItemActivityInput.close()
    }
    fun presentFaqItem(item: FaqItem): Unit {
        val faqItemActivityInput: FaqItemActivityInput = activity.get()
        if (faqItemActivityInput != null) {
        faqItemActivityInput.displayFaqItem(item)
    }
}
