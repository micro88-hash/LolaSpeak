package com.lolaspeak.lolaspeak.modules.grammar.model

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel as NetworkGrammarLevel

data class GrammarLevel(
    val id: Int,
    val name: String,
    val progress: Float
) {
    constructor(model: NetworkGrammarLevel) : this(
        model.id,
        model.name,
        if (model.total != 0) {
            model.completed.toFloat() / model.total.toFloat()
        } else {
            0f
        }
    )
}
