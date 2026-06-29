package com.lolaspeak.lolaspeak.modules.faqitem.presenter

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
interface FaqItemPresenterInput {

    fun close(): Unit
    fun presentFaqItem(item: FaqItem): Unit
}
