package com.lolaspeak.lolaspeak.modules.journey.networking

import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowData
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyFlowType
import com.lolaspeak.lolaspeak.networking.BackendService
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.feedbacks.JourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.feedbacks.NewJourneyItemFeedbackRequestData
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyItemProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyResponse
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyUpdates
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyItemTypeData
import com.lolaspeak.lolaspeak.networking.model.journey_v4.JourneyResponseV4
import com.lolaspeak.lolaspeak.networking.model.progress.CourseCompletedInfo

class JourneyNetworking(
    private val apiService: BackendService
) : JourneyNetworkingInput {

    override suspend fun getJourneyFlowVersion(): JourneyFlowData {
        return try {
            val response = apiService.getJourneyFlowVersion()
            JourneyFlowData.parse(response)
        } catch (_: Exception) {
            JourneyFlowData(useBothFlows = true, currentFlow = JourneyFlowType.UNDEFINED)
        }
    }

    override suspend fun getJourneysOldFlow(): JourneyResponse? {
        return try {
            apiService.getJourneysV2()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getJourneysNewFlow(): JourneyResponseV4? {
        return try {
            apiService.getJourneysV4()
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun getJourneysNewFlow(sectionId: Int): JourneyResponseV4? {
        return try {
            apiService.getJourneysV4(sectionId)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun startStreakChallenge() {
        try {
            apiService.startStreakChallenge()
        } catch (_: Exception) {
        }
    }

    override suspend fun checkCourseIsCompleted(courseId: Int): CourseCompletedInfo? {
        return try {
            apiService.checkCourseIsCompleted(courseId)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun checkJourneyUpdates(
        unitId: Int,
        currentItemType: String,
        currentItemState: String
    ): JourneyUpdates? {
        return try {
            apiService.checkJourneyUpdates(unitId, currentItemType, currentItemState)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun sendJourneyItemFeedback(data: JourneyItemFeedbackRequestData) {
        try {
            apiService.sendJourneyItemFeedback(data)
        } catch (_: Exception) {
        }
    }

    override suspend fun sendNewJourneyItemFeedback(data: NewJourneyItemFeedbackRequestData) {
        try {
            apiService.sendNewJourneyItemFeedback(data)
        } catch (_: Exception) {
        }
    }

    override suspend fun saveJourneyWordsState(
        itemId: Int,
        request: JourneyWordsProgressRequest
    ): OkResponse? {
        return try {
            apiService.saveJourneyWordsState(itemId, request)
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun saveJourneyV3ItemProgress(
        itemId: Int,
        includeTips: Boolean
    ): OkResponse? {
        return try {
            apiService.saveJourneyV3ItemProgress(
                JourneyItemProgressRequest(includeTips = includeTips, itemId = itemId)
            )
        } catch (_: Exception) {
            null
        }
    }

    override suspend fun completeJourneyItemIfFinished(itemId: Int): Boolean {
        return try {
            apiService.completeJourneyItemIfFinished(itemId)
        } catch (_: Exception) {
            false
        }
    }

    override suspend fun saveJourneyItemType(data: JourneyItemTypeData): OkResponse? {
        return try {
            apiService.saveJourneyItemType(data)
        } catch (_: Exception) {
            null
        }
    }
}
