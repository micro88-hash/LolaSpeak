package com.lolaspeak.lolaspeak.modules.faqlist.interactor

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem
interface FaqListInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun questionTextChanged(text: String): Unit
    fun requestFaqItem(item: FaqItem): Unit
    fun sendQuestion(text: String): Unit
}
