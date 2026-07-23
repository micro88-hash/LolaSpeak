package com.lolaspeak.lolaspeak.modules.faqlist.presenter

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListPresenterInput {

    fun close()

    fun presentFaqItems(items: List<FaqItem>)

    fun presentFaqItem(item: FaqItem)

    fun presentLoaderState(visible: Boolean)

    fun presentSendButtonState(enabled: Boolean)

    fun presentGratitudeBanner()
}
