package com.lolaspeak.lolaspeak.modules.grammar.model

import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExercise
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTopic as NetworkGrammarTopic

data class GrammarTopic(
    val id: Int,
    val completed: Int,
    val total: Int,
    val name: String,
    val available: Boolean,
    val isExpanded: Boolean,
    val exercises: List<GrammarExercise>
) {
    constructor(
        model: NetworkGrammarTopic,
        isSubscribed: Boolean,
        isExpanded: Boolean
    ) : this(
        model.id,
        model.completed,
        model.total,
        model.name,
        if (model.locked) {
            if (isSubscribed) true else false
        } else {
            true
        },
        isExpanded,
        model.items
    )
}
