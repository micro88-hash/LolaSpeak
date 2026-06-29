package com.lolaspeak.lolaspeak.networking.model.grammar

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.google.gson.annotations.SerializedName
@Parcelize
data class GrammarNextPractice(
    @SerializedName("cefr_level")
    val cefrLevel: GrammarCefrLevel,
    val id: Int,
    val locked: Boolean,
    @SerializedName("program_id")
    val programId: Int,
    val started: Boolean,
    val state: GrammarExerciseState,
    val type: GrammarExerciseType
) : Parcelable
