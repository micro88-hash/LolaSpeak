package com.lolaspeak.lolaspeak.modules.chatpractice.model

import androidx.annotation.DrawableRes
import com.lolaspeak.lolaspeak.R

enum class ChatMessagePlaybackSpeed(
    val value: Float,
    @DrawableRes val icon: Int,
) {
    NORMAL(1.0f, R.drawable.ic_chats_speed_normal),
    SLOW(0.75f, R.drawable.ic_chats_speed_slow)
}
