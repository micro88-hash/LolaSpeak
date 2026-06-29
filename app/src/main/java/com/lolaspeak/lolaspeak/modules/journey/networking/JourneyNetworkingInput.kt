package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo
import kotlin.Unit
import kotlin.coroutines.Continuation
interface JourneyNetworkingInput {

    suspend fun checkCourseIsCompleted(i: Int): Any
    suspend fun checkJourneyUpdates(i: Int, str: String, str2: String): Any
    suspend fun getJourneyFlowVersion(): Any
    suspend fun getJourneysNewFlow(i: Int): Any
    suspend fun getJourneysNewFlow(): Any
    suspend fun getJourneysOldFlow(): Any
    suspend fun saveJourneyItemType(journeyItemTypeData: JourneyItemTypeData): Any
    suspend fun saveJourneyV3ItemProgress(i: Int, z: Boolean): Any
    suspend fun saveJourneyWordsState(i: Int, journeyWordsProgressRequest: JourneyWordsProgressRequest): Any
    suspend fun sendJourneyItemFeedback(journeyItemFeedbackRequestData: JourneyItemFeedbackRequestData): Any
    suspend fun sendNewJourneyItemFeedback(newJourneyItemFeedbackRequestData: NewJourneyItemFeedbackRequestData): Any
    suspend fun startStreakChallenge(): Any
}
