package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "reading_chat_partner_info",
    indices = [Index("position")]
)
data class ReadingChatPartnerInfo(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?,
    val cover: String?,
    val position: Int,           // added for relation order
)
