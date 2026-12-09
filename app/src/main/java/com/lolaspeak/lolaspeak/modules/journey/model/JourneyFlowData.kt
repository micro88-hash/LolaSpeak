package com.lolaspeak.lolaspeak.modules.journey.model

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyFlowVersionResponse

data class JourneyFlowData(
    val useBothFlows: Boolean,
    val currentFlow: JourneyFlowType
) {

    companion object {

        fun parse(model: JourneyFlowVersionResponse): JourneyFlowData {
            val journeyFlowType = JourneyFlowType.V3
            //TODO: always use v3 (pro version - my thought)
            /*
            val journeyFlowType = when (model.currentFlow) {
                "v2" -> JourneyFlowType.V2
                "v3" -> JourneyFlowType.V3
                else -> JourneyFlowType.UNDEFINED
            }
            */

            return JourneyFlowData(
                useBothFlows = model.useBothFlows,
                currentFlow = journeyFlowType
            )
        }
    }
}
