package com.lolaspeak.lolaspeak.database.entity.pronunciation


data class TranscriptionElement(
    val symb: String,
    val audio: String,
    val watchVideoId: Int,
    val watchVideoCover: String?,
    val watchImageCover: String?,
    val example: String?
)
