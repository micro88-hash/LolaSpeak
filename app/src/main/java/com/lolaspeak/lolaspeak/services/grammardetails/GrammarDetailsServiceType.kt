package com.lolaspeak.lolaspeak.services.grammardetails

import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem

interface GrammarDetailsServiceType {

    suspend fun getGrammarDetails(
        sentence: String,
        targetSentence: String,
        language: String,
        task: String?,
        assignmentText: String?
    ): List<GrammarDetailsItem>?

    companion object {
        const val SERVICE_GRAMMAR_DETAILS_PATH = "http://188.166.94.9:8882/grammar_details"
        const val SERVICE_GRAMMAR_DETAILS_USER_NAME = "free-speaking-user-13"
        const val SERVICE_GRAMMAR_DETAILS_PASSWORD = "free-speaking-user-13-pswd"
    }
}
