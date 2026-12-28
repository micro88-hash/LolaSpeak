package com.lolaspeak.lolaspeak.database.entity.pronunciation

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationProgress

@Entity(
    tableName = "pronunciation_phrase_info",
    indices = [Index(value = ["packId", "position"])]
)
data class PronunciationPhraseInfo(
    @PrimaryKey
    val id: Int,
    val packId: Int? = 0,
    val position: Int? = 0,         // added from api
    val text: String,
    val coverImage: String? = "",
    val coverVideo: String? = "",
    val transcription: String,
    val audio: String? = "",
    val translation: String,
)

fun PronunciationPhraseInfo.toPronunciationPhraseEntity(progress: PronunciationProgress?) = PronunciationPhrase(
    id = id,
    text = text,
    position = position,
    coverImage = coverImage,
    coverVideo = coverVideo,
    transcription = transcription,
    audio = audio,
    translation = transcription,
    progress = progress
)
