package com.lolaspeak.lolaspeak.database.entity.chatpractice

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "free_speaking_item_chat_map",
    indices = [Index("itemId", unique = true)])
data class FreeSpeakingItemChatMap(
    @PrimaryKey(autoGenerate = true)
    val chatId: Int = 0,
    val itemId: Int,
)
