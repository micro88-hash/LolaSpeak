package com.lolaspeak.lolaspeak.modules.readingchats.interactor

import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem
interface ReadingChatsInteractorInput {

    fun close(): Unit
    fun onResume(): Unit
    fun requestChatDifficultySelector(): Unit
    fun selectChatPartner(chatPartner: ChatPartnerItem): Unit
    fun setSelectedChatDifficulty(chatDifficulty: ChatDifficulty, userInvoked: Boolean): Unit
    fun setSelectedChatId(position: Int): Unit
    fun startSelectedChat(): Unit
}
