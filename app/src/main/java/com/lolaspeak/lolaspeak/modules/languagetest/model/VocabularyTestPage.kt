package com.lolaspeak.lolaspeak.modules.languagetest.model

import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchListItem

data class VocabularyTestPage(
    val level: VocabularyTestWordsLevel,
    var items: List<FirstLaunchListItem>
)
