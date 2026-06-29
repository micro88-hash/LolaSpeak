package com.lolaspeak.lolaspeak.modules.inbox.router



interface InboxRouterInput {

    fun close(): Unit
    fun openTipsActivity(tipId: Int): Unit
}
