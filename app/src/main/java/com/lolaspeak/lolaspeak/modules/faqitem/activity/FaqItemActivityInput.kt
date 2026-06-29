package com.lolaspeak.lolaspeak.modules.faqitem.activity

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
interface FaqItemActivityInput {

    fun close(): Unit
    fun displayFaqItem(item: FaqItem): Unit
}
