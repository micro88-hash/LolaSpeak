package com.lolaspeak.lolaspeak.modules.speak.networking

import com.lolaspeak.lolaspeak.networking.model.speak.SpeakResponse

interface SpeakNetworkingInput {
    suspend fun getSpeakData(): SpeakResponse?
}
