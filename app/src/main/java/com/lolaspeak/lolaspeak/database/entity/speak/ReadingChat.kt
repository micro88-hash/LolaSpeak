package com.lolaspeak.lolaspeak.database.entity.speak

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.Int

@Entity(
    tableName = "reading_chat",
    indices = [Index(value = ["partnerId", "position"])]
)
data class ReadingChat( /* ReadingChatPreview */
    @PrimaryKey
    val id: Int,
    val partnerId: Int?,            // added for relation
    val position: Int,              // added for relation order in Partner
    val title: String,
    val cover: String?,
    val preview: String?,
    val previewFirstFrame: String?,
    val theme: String? = null       // TODO: added from details api
) {
    val available: Boolean get() = true
}
