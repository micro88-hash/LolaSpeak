package com.lolaspeak.lolaspeak.modules.inbox.model

data class InboxItem(
    val tipId: Int = 0,
    var title: String = "",
    var description: String = "",
    var imageUrl: String = "",
    var isViewed: Boolean = false
)
