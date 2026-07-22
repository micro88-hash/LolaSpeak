package com.lolaspeak.lolaspeak.modules.grammardetails.model

import com.lolaspeak.lolaspeak.services.grammardetails.model.GrammarDetailsItem as ServiceGrammarDetailsItem

data class GrammarDetailsItem(
    val item: ServiceGrammarDetailsItem,
    var isExpanded: Boolean = false
)
