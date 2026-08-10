package com.lolaspeak.lolaspeak.database.entity.grammar

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import java.util.Date

/***
 * network model : [GrammarHistoryRequest]
 * */
@Entity(tableName = "grammar_history",
    indices = [
        Index("programId"),
        Index("itemId", "itemType")
    ])
data class GrammarHistory(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val programId: Int,
    val itemId: Int,
    val itemType: GrammarExerciseType,

    val createdAt: Date = Date(),

    val updatedAt: Date = Date()
)

fun GrammarHistoryRequest.toEntity(): GrammarHistory {
    return GrammarHistory(programId = grammarProgram, itemId = itemId, itemType = itemType)
}