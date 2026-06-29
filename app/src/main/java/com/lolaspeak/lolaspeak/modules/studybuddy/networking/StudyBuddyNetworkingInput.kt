package com.lolaspeak.lolaspeak.modules.studybuddy.networking

import com.facebook.login.LoginLogger
import com.lolaspeak.lolaspeak.networking.model.languages.SupportedLanguagesResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyDataResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyIsAvailableResponse
import com.lolaspeak.lolaspeak.networking.model.studybuddy.StudyBuddyVoiceOversResponse
import kotlin.Unit
import kotlin.coroutines.Continuation
interface StudyBuddyNetworkingInput {

    suspend fun getStudyBuddyData(z: Boolean): Any
    suspend fun getStudyBuddyIsAvailable(): Any
    suspend fun getStudyBuddyLanguages(): Any
    suspend fun getStudyBuddyVoiceOvers(): Any
    suspend fun notifyStudyBuddyFinished(): Any
    suspend fun saveStudyBuddyPhraseStatistics(i: Int, z: Boolean, z2: Boolean, num: Integer): Any
}
