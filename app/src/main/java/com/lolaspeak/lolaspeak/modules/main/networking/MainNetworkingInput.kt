package com.lolaspeak.lolaspeak.modules.main.networking

import com.lolaspeak.lolaspeak.networking.model.main.HealthCheckResponse

interface MainNetworkingInput {
    suspend fun healthCheck(): HealthCheckResponse?
    suspend fun prepareUnspeakable()
    suspend fun getShowWinbackOffer(): Boolean

    /** The first-launch questionnaire reached its last page (DB table user_preferences). */
    suspend fun isOnboardingQuestionnaireFinished(): Boolean
}
