package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarCefrLevel as GrammarCefrLevelModel


@Entity(tableName = "grammar_cefr_level")
data class GrammarCefrLevel(
    @PrimaryKey
    val id: Int,
    val name: String
)

fun GrammarCefrLevel.toModel(): GrammarCefrLevelModel {
    return GrammarCefrLevelModel(
        id = id,
        name = name
    )
}