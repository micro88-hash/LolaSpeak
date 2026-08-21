package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement

@Entity(
    tableName = "transcription_element",
    indices = [
        Index(
            value = ["symb"],
            unique = true
        )
    ]
)
data class TranscriptionElementInfo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val symb: String,
    val audio: String,
    val watchVideoId: Int,
    val watchVideoCover: String?,
    val watchImageCover: String?,
    val example: String?
)

fun TranscriptionElementInfo.toTranscriptionElementEntity() = TranscriptionElement(
    symb = symb,
    audio = audio,
    watchVideoId = watchVideoId,
    watchVideoCover = watchVideoCover,
    watchImageCover = watchImageCover,
    example = example
)
