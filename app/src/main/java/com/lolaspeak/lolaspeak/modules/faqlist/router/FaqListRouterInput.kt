package com.lolaspeak.lolaspeak.modules.faqlist.router

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListRouterInput {

    fun close()

    fun openFaqItem(item: FaqItem)
}
