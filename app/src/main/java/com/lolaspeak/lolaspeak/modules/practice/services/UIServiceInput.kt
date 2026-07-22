package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.modules.practice.model.PracticeMode
import com.lolaspeak.lolaspeak.modules.practice.model.PracticeState

interface UIServiceInput {
    fun setMode(mode: PracticeMode)

    fun setNonePauseMode(nonePauseMode: Boolean)

    fun setState(state: PracticeState)

    fun setSubtitlesState(titleState: TitleState, translationState: TitleState)
}
