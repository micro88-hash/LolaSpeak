package com.lolaspeak.lolaspeak.modules.watch.model

data class WatchPackItemVideo(
    val tipId: Int,
    val packId: Int,
    val name: String,
    val coverImage: String,
    val coverShape: WatchPackItemCoverShape,
    val duration: String,
    var isCompleted: Boolean,
    var isViewed: Boolean,
    var isAvailable: Boolean,
    var isSeeMoreItem: Boolean = false,
    val type: WatchPackItemType
)
