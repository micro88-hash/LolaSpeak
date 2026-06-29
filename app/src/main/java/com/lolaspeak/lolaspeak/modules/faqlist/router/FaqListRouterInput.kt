package com.lolaspeak.lolaspeak.modules.faqlist.router

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
interface FaqListRouterInput {

    fun close(): Unit
    fun openFaqItem(item: FaqItem): Unit
}
