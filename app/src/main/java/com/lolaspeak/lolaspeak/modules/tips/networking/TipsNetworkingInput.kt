package com.lolaspeak.lolaspeak.modules.tips.networking

import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsData
import com.lolaspeak.lolaspeak.networking.model.tips.TipsProgressRequestData
import com.lolaspeak.lolaspeak.networking.model.watchvideo.WatchVideoProgressRequestData

interface TipsNetworkingInput {
    suspend fun getEpisodeTips(episodeId: Int): TipsData?
    suspend fun getEpisodeTipsFromJourney(episodeId: Int, unitId: Int): TipsData?
    suspend fun getTip(tipId: Int): TipsData?
    suspend fun saveTipProgress(tipsProgress: TipsProgressRequestData)
    suspend fun saveWatchProgress(watchProgress: WatchVideoProgressRequestData)
    suspend fun getWatchVideo(videoId: Int): TipsData?
}
