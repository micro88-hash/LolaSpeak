package com.lolaspeak.lolaspeak.services.grammardetails

import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem
import java.util.List
import kotlin.coroutines.Continuation
interface GrammarDetailsServiceType {

    suspend fun getGrammarDetails(str: String, str2: String, str3: String, str4: String, str5: String, continuation: Continuation<List<GrammarDetailsItem>?>): Any
    fun Companion(): new
}
