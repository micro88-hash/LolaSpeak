package com.lolaspeak.lolaspeak.modules.faqlist.activity

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListActivityInput {

    fun close()

    fun displayFaqItems(items: List<FaqItem>)

    fun displayFaqItem(item: FaqItem)

    fun displayLoaderState(visible: Boolean)

    fun displaySendButtonState(enabled: Boolean)

    fun displayGratitudeBanner()
}
