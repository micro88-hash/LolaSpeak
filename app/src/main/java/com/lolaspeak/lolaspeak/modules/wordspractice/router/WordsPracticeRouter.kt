package com.lolaspeak.lolaspeak.modules.wordspractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import java.lang.ref.WeakReference

class WordsPracticeRouter(
    private val activity: WeakReference<WordsPracticeActivity>,
) : WordsPracticeRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String) {
        val wordsPracticeActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.WORDS,
            contentId,
            null,
            extendedType,
            extendedContent,
            null,
            null,
            null,
        ).show(wordsPracticeActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openGrammarIssueReportModal(contentId: Int) {
        val wordsPracticeActivity = activity.get() ?: return
        FeedbackFragment.newInstance(
            FeedbackDialogKind.REPORT,
            null,
            null,
            null,
            IssueReportSource.GRAMMAR_EXERCISE,
            contentId,
            null,
            null,
            null,
            null,
            null,
            null,
        ).show(wordsPracticeActivity.supportFragmentManager, FeedbackFragment.TAG)
    }

    override fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        words: List<Int>,
        correctAmount: Int,
        exercisesAmount: Int,
        wordsLearnedBeforePractice: Int,
        wordsInProgressBeforePractice: Int,
    ) {
        val wordsPracticeActivity = activity.get() ?: return
        val intent = Intent(wordsPracticeActivity, WordsRewardActivity::class.java).apply {
            putExtra(WordsRewardActivity.WORDS_EXTRA, words.toIntArray())
            putExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, correctAmount)
            putExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, exercisesAmount)
            putExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, wordsLearnedBeforePractice)
            putExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, wordsInProgressBeforePractice)
        }
        try {
            launcher.launch(intent)
        } catch (_: Exception) {
        }
    }

    override fun openGrammarRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        nextPracticeAvailable: Boolean,
    ) {
        val wordsPracticeActivity = activity.get() ?: return
        val intent = Intent(wordsPracticeActivity, GrammarRewardActivity::class.java).apply {
            putExtra("QUALITY_EXTRA", quality)
            putExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, nextPracticeAvailable)
        }
        try {
            launcher.launch(intent)
        } catch (_: Exception) {
        }
    }

    override fun openCantSpeakHint() {
        val wordsPracticeActivity = activity.get() ?: return
        LockedContentHint.INSTANCE.newInstance(
            0,
            R.string.words_practice_speak_mode_skip_modal,
            R.string.words_practice_speak_mode_skip_modal_button,
        ).show(wordsPracticeActivity.supportFragmentManager, LockedContentHint.TAG)
    }

    override fun openTheory(theoryId: Int) {
        val wordsPracticeActivity = activity.get() ?: return
        val intent = Intent(wordsPracticeActivity, GrammarTheoryActivity::class.java).apply {
            putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId)
            putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
            putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, GrammarExerciseSource.EXERCISES)
        }
        wordsPracticeActivity.startActivity(intent)
    }
}
