package com.lolaspeak.lolaspeak.services.offlinespeech

import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult

/** Android side of [GrammarCompare] (`shared` module, also used by the web and PC versions): returns the app's [GrammarResult]. */
object LocalGrammarCompare {

    fun compare(recognized: String, target: String?, withNativeness: Boolean, goalText: String?): GrammarResult =
        GrammarCompare.compare(recognized, target, withNativeness, goalText).toResult()

    /** See [GrammarCompare.fromCorrection]. */
    fun fromCorrection(
        recognized: String,
        corrected: String?,
        natural: String?,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
    ): GrammarResult = GrammarCompare.fromCorrection(recognized, corrected, natural, target, withNativeness, goalText).toResult()

    private fun GrammarDiff.toResult() = GrammarResult(
        similarity = similarity,
        correctedSentence = correctedSentence,
        inserts = inserts.map { GrammarResult.Insert(it.recognizedInsertPosition, it.improved.toRange()) },
        deletions = deletions.map { GrammarResult.Deletion(it.recognized.toRange()) },
        replaces = replaces.map { GrammarResult.Replace(it.recognized.toRange(), it.improved.toRange()) },
        equals = equals.map { GrammarResult.Equal(it.recognized.toRange(), it.improved.toRange()) },
        recognizedSentenceList = recognizedSentenceList,
        improvedSentenceList = improvedSentenceList,
        nativeness = nativeness?.let { GrammarResult.Nativeness(it.level, it.isNative, it.nativePhrase, it.userPhrase) },
        goalCompleted = goalCompleted,
    )

    private fun GrammarDiff.Range.toRange() = GrammarResult.Range(start, end, length)
}
