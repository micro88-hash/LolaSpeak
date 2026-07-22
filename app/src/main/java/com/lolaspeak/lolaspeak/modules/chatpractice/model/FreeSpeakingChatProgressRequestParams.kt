package com.lolaspeak.lolaspeak.modules.chatpractice.model

import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

data class FreeSpeakingChatProgressRequestParams(
    val chatId: Int,
    val audioPath: String,
    val videoPath: String,
    val previewPath: String,
    val recognizedString: String,
    val grammarResult: GrammarResult?,
    val quality: Float
)
