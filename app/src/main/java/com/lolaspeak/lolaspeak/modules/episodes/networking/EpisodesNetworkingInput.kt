package com.lolaspeak.lolaspeak.modules.episodes.networking

import com.lolaspeak.lolaspeak.networking.model.episodes.CourseData
import kotlin.coroutines.Continuation
interface EpisodesNetworkingInput {

    suspend fun getCourse(i: Int): Any
}
