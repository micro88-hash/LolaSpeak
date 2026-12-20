package com.lolaspeak.lolaspeak.networking.model.firstlaunch

import com.google.gson.annotations.SerializedName

enum class GrammarTestItemType {
    @SerializedName("multiple_choice")
    MULTIPLE_CHOICE,
    @SerializedName("fill_in_blank")
    FILL_IN_BLANK
}
