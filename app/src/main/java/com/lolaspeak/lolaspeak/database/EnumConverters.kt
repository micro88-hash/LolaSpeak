package com.lolaspeak.lolaspeak.database

import androidx.room.TypeConverter
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseState
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhraseContentKind

class EnumConverters {

    @TypeConverter
    fun fromContentKind(kind: GrammarSpeakingPhraseContentKind): String {
        return kind.name
    }
    @TypeConverter
    fun toContentKind(value: String): GrammarSpeakingPhraseContentKind {
        return GrammarSpeakingPhraseContentKind.valueOf(value)
    }

    @TypeConverter
    fun fromExerciseType(kind: GrammarExerciseType): String {
        return kind.name
    }
    @TypeConverter
    fun toExerciseType(value: String): GrammarExerciseType {
        return GrammarExerciseType.valueOf(value)
    }

    @TypeConverter
    fun fromExerciseState(kind: GrammarExerciseState): String {
        return kind.name
    }
    @TypeConverter
    fun toExerciseState(value: String): GrammarExerciseState {
        return GrammarExerciseState.valueOf(value)
    }

    @TypeConverter
    fun fromChatDifficulty(kind: ChatDifficulty): String {
        return kind.name
    }
    @TypeConverter
    fun toChatDifficulty(value: String): ChatDifficulty {
        return ChatDifficulty.valueOf(value)
    }
}