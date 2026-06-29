package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData
import kotlin.Unit
import kotlin.coroutines.Continuation
interface TipsNetworkingInput {

    suspend fun getEpisodeTips(i: Int): Any
    suspend fun getEpisodeTipsFromJourney(i: Int, i2: Int): Any
    suspend fun getTip(i: Int): Any
    suspend fun getWatchVideo(i: Int): Any
    suspend fun saveTipProgress(tipsProgressRequestData: TipsProgressRequestData): Any
    suspend fun saveWatchProgress(watchVideoProgressRequestData: WatchVideoProgressRequestData): Any
}
