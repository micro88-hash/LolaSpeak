package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class TranscriptionElement(
    val audio: String,
    val example: String?,
    val symb: String,
    val watchImageCover: String?,
    val watchVideoCover: String?,
    val watchVideoId: Int
)
