package com.lolaspeak.lolaspeak.networking.model.grammar

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
data class GrammarNextPractice(
    val id: Int,
    val type: GrammarExerciseType,
    val state: GrammarExerciseState,
    val started: Boolean,
    @SerializedName("program_id")
    val programId: Int,
    val locked: Boolean,
    @SerializedName("cefr_level")
    val cefrLevel: GrammarCefrLevel,
) : Parcelable
