package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.media3.common.MimeTypes
import androidx.room.ColumnInfo

data class TranscriptionElement(
    val audio: String,
    val example: String?,
    val symb: String,
    @ColumnInfo("watch_image_cover")
    val watchImageCover: String?,
    @ColumnInfo("watch_video_cover")
    val watchVideoCover: String?,
    @ColumnInfo("watch_video_id")
    val watchVideoId: Int
)
