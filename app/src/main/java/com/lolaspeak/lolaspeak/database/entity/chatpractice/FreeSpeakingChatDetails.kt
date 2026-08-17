package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Embedded
import androidx.room.Relation
import com.lolaspeak.lolaspeak.database.entity.speak.FreeSpeakingItemInfo
import com.lolaspeak.lolaspeak.networking.model.chatpractice.FreeSpeakingChatDetails as FreeSpeakingChatDetailsModel

data class FreeSpeakingChatDetails(
    @Embedded
    val map: FreeSpeakingItemChatMap,

    @Relation(
        parentColumn = "itemId",
        entityColumn = "id"
    )
    val room: FreeSpeakingItemInfo,
    
    @Relation(
        parentColumn = "chatId",
        entityColumn = "chatId"
    )
    val messages: List<FreeSpeakingChatMessage>?
) {
    val chatId: Int                 get() = map.chatId
    val voiceType: String?          get() = room.voiceType
    val task: String?               get() = messages?.last()?.aiTask
    val taskTranslation: String?    get() = messages?.last()?.aiTask
    val totalTasks: Int             get() = room.goalsCount
    val totalTasksCompleted: Int    get() = messages?.count { it.isAiTaskCompleted } ?: 0
    val isNew: Boolean              get() = (messages?.size ?: 0) <= 1
    val completed: Boolean          get() = totalTasks <= totalTasksCompleted
    val description: String?        get() = room.description
    val maxUsersPhraseCount: Int?   get() = room.maxUsersPhraseCount
    val image: String?              get() = room.image
    val smallImage: String?         get() = room.smallImage
    val smallestImage: String?      get() = room.smallestImage

    fun toModel() = FreeSpeakingChatDetailsModel(
        messages = messages?.map { it.toModel() } ?: listOf(),
        task = task,
        taskTranslation = taskTranslation,
        chatId = chatId,
        totalTasks = totalTasks,
        totalTasksCompleted = totalTasksCompleted,
        isNew = isNew,
        completed = completed,
        voiceType = voiceType,
        description = description,
        maxUsersPhraseCount = maxUsersPhraseCount,
        image = image,
        smallImage = smallImage,
        smallestImage = smallestImage,
    )
}
