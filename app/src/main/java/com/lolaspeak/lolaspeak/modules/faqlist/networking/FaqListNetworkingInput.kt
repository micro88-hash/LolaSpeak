package com.lolaspeak.lolaspeak.modules.faqlist.networking

import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse

interface FaqListNetworkingInput {

    suspend fun getFaq(): FaqResponse?
}
