package com.lolaspeak.lolaspeak.modules.watch.model

import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo

data class WatchPackItem(
    val id: Int,
    val name: String,
    val coverShape: WatchPackItemCoverShape,
    val isWholeCollection: Boolean,
    val videos: List<WatchPackItemVideo>,
    val completedCount: Int,
    val totalCount: Int,
    val type: WatchPackItemType,
    val youtubeVideo: YoutubeVideo? = null
) {
    constructor(youtubeVideo: YoutubeVideo, youtubeVideosCount: Int) : this(
        0,
        "",
        WatchPackItemCoverShape.ROUND,
        true,
        emptyList(),
        0,
        youtubeVideosCount,
        WatchPackItemType.YOUTUBE,
        youtubeVideo
    )

    companion object {
        private const val ITEM_TYPE_GIFTS = "GIFTS"
        private const val ITEM_COVER_SHAPE_SQUARED = "SQUARED"

        fun parseItemType(itemType: String): WatchPackItemType {
            return if (itemType == ITEM_TYPE_GIFTS) {
                WatchPackItemType.GIFTS
            } else {
                WatchPackItemType.NORMAL
            }
        }

        fun parseItemCoverShape(itemCoverShape: String): WatchPackItemCoverShape {
            return if (itemCoverShape == ITEM_COVER_SHAPE_SQUARED) {
                WatchPackItemCoverShape.SQUARE
            } else {
                WatchPackItemCoverShape.ROUND
            }
        }
    }
}
