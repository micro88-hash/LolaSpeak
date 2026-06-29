package com.lolaspeak.lolaspeak.modules.recent.interactor

import com.lolaspeak.lolaspeak.modules.recent.model.RecentActivityItem
interface RecentInteractorInput {

    fun close(): Unit
    fun initialize(): Unit
    fun requestRecentItem(item: RecentActivityItem): Unit
}
