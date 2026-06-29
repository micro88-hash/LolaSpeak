package com.lolaspeak.lolaspeak.modules.faqlist.networking

import com.lolaspeak.lolaspeak.networking.model.faq.FaqResponse
import kotlin.coroutines.Continuation
interface FaqListNetworkingInput {

    suspend fun getFaq(): Any
}
