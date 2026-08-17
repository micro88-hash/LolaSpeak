package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity("reading_chat_partner_info")
data class ReadingChatPartnerInfo(
    @PrimaryKey
    val id: Int,
    val name: String,
    val description: String?,
    val cover: String?,
    val position: Int,           // added for relation order
)
