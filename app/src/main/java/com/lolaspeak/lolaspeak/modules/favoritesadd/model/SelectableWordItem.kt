package com.lolaspeak.lolaspeak.modules.favoritesadd.model

class SelectableWordItem(
    var state: State,
    val startIndex: Int = 0,
    val endIndex: Int = 0
) {
    enum class State {
        DISABLED,
        NORMAL,
        SELECTED
    }
}
