package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity

@Entity("private_free_speaking_item_ai_content",
    primaryKeys = ["itemId", "msgPos"]
)
data class PrivateFreeSpeakingTempAiTask(
    val itemId: Int,
    val aiMessage: String?,
    val aiTask: String?,
    val msgPos: Int,
    val isUserPhrase: Boolean = false,
)
