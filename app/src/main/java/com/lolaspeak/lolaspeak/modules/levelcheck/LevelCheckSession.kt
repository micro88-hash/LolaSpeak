package com.lolaspeak.lolaspeak.modules.levelcheck

import com.google.gson.Gson
import com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckContent
import com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckQuestion
import com.lolaspeak.lolaspeak.database.entity.levelcheck.LevelCheckResultRow
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel

/**
 * One run of the level check: the questions in their order (easiest first), the options of every question in a
 * shuffled order, the answers so far and the score. Pure Kotlin; LevelCheckActivity shows it and saves [toRow]
 * after every answer.
 */
class LevelCheckSession(
    content: LevelCheckContent,
    val declaredLevel: String?,
    val startedAt: Long = System.currentTimeMillis(),
    shuffle: (List<String>) -> List<String> = { it.shuffled() },
) {
    data class Answer(val question: Int, val answer: String?, val correct: Boolean, val flagged: Boolean)

    /** A question with its options in the order they are shown; [correctIndex] points into [options]. */
    class Item(val question: LevelCheckQuestion, val label: String, val options: List<String>) {
        val correctIndex: Int = options.indexOf(question.options[question.answer])
    }

    val items: List<Item> = content.questions.map { question ->
        Item(question, content.types[question.type] ?: "", shuffle(question.options))
    }

    var rowId: Long = 0
    private val answers = mutableListOf<Answer>()
    private val flagged = mutableSetOf<Int>()

    val total: Int get() = items.size
    val position: Int get() = answers.size
    val isFinished: Boolean get() = answers.size >= items.size
    val current: Item? get() = items.getOrNull(answers.size)
    val correctCount: Int get() = answers.count { it.correct }

    /** Records the answer to the current question: an index into its options, or null for "I don't know". */
    fun answer(optionIndex: Int?): Answer {
        val item = current ?: throw IllegalStateException("the level check is finished")
        val chosen = optionIndex?.let { item.options[it] }
        val answer = Answer(item.question.id, chosen, optionIndex == item.correctIndex, item.question.id in flagged)
        answers.add(answer)
        return answer
    }

    /** The flag button: the user reports the current question. */
    fun flagCurrent() {
        current?.let { flagged.add(it.question.id) }
    }

    /** CEFR level of the answers: see [levelFor]. */
    val cefrLevel: String get() = levelFor(items.map { it.question.cefr }.zip(answersByItem()))

    val appLevel: EnglishLevel get() = appLevelFor(cefrLevel)

    private fun answersByItem(): List<Boolean> = items.indices.map { answers.getOrNull(it)?.correct == true }

    fun toRow(status: String, finishedAt: Long? = null): LevelCheckResultRow = LevelCheckResultRow(
        id = rowId,
        startedAt = startedAt,
        finishedAt = finishedAt,
        status = status,
        declaredLevel = declaredLevel,
        correct = correctCount,
        total = total,
        cefrLevel = if (status == LevelCheckResultRow.STATUS_COMPLETED) cefrLevel else null,
        appLevel = if (status == LevelCheckResultRow.STATUS_COMPLETED) appLevel.name else null,
        answers = Gson().toJson(answers),
    )

    companion object {
        val TIERS = listOf("A1", "A2", "B1", "B2")

        /**
         * A tier passes when at least half of its questions are right. The level is the highest tier that passes
         * together with every tier below it (A1 at least); all questions right is C1.
         */
        fun levelFor(results: List<Pair<String, Boolean>>): String {
            if (results.isNotEmpty() && results.all { it.second }) return "C1"
            var level = "A1"
            for (tier in TIERS) {
                val inTier = results.filter { it.first == tier }
                if (inTier.isEmpty()) continue
                if (inTier.count { it.second } * 2 < inTier.size) break
                level = tier
            }
            return level
        }

        fun appLevelFor(cefr: String): EnglishLevel = when (cefr) {
            "A1", "A2" -> EnglishLevel.BEGINNER
            "B1" -> EnglishLevel.INTERMEDIATE
            else -> EnglishLevel.ADVANCED
        }
    }
}
