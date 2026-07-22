package com.lolaspeak.lolaspeak.modules.studybuddy.networking

import com.lolaspeak.lolaspeak.networking.NetworkApiService
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyPhraseStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse

class StudyBuddyNetworking(
    private val apiService: NetworkApiService
) : StudyBuddyNetworkingInput {

    override suspend fun getStudyBuddyData(collaborative: Boolean): StudyBuddyDataResponse? {
        return try {
            val collaborativeInt = if (collaborative) 1 else 0
            apiService.getStudyBuddyData(collaborativeInt)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun getStudyBuddyVoiceOvers(): StudyBuddyVoiceOversResponse? {
        return try {
            apiService.getStudyBuddyVoiceOvers()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveStudyBuddyPhraseStatistics(
        phraseId: Int,
        skipped: Boolean,
        correct: Boolean,
        attempts: Int?
    ) {
        try {
            apiService.saveStudyBuddyPhraseStatistics(
                StudyBuddyPhraseStatisticsRequest(
                    phraseId = phraseId,
                    action = if (skipped) "skip" else "practice",
                    correct = if (correct) 1 else 0,
                    attempts = attempts
                )
            )
        } catch (_: Exception) {
        }
    }

    override suspend fun getStudyBuddyIsAvailable(): StudyBuddyIsAvailableResponse? {
        return try {
            apiService.getStudyBuddyIsAvailable()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun notifyStudyBuddyFinished() {
        try {
            apiService.notifyStudyBuddyFinished()
        } catch (_: Exception) {
        }
    }

    override suspend fun getStudyBuddyLanguages(): SupportedLanguagesResponse? {
        return try {
            apiService.getStudyBuddyLanguages()
        } catch (e: Exception) {
            null
        }
    }
}
