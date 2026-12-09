package com.lolaspeak.lolaspeak.modules.studybuddy.networking

import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse

interface StudyBuddyNetworkingInput {
    suspend fun getStudyBuddyData(collaborative: Boolean): StudyBuddyDataResponse?
    suspend fun getStudyBuddyVoiceOvers(): StudyBuddyVoiceOversResponse?
    suspend fun saveStudyBuddyPhraseStatistics(
        phraseId: Int,
        skipped: Boolean,
        correct: Boolean,
        attempts: Int?
    )
    suspend fun getStudyBuddyIsAvailable(): StudyBuddyIsAvailableResponse?
    suspend fun notifyStudyBuddyFinished()
    suspend fun getStudyBuddyLanguages(): SupportedLanguagesResponse?
}
