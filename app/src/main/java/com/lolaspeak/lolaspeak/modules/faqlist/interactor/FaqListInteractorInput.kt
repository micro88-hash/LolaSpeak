package com.lolaspeak.lolaspeak.modules.faqlist.interactor

import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem

interface FaqListInteractorInput {

    fun close()

    fun initialize()

    fun requestFaqItem(item: FaqItem)

    fun questionTextChanged(text: String)

    fun sendQuestion(text: String)
}
