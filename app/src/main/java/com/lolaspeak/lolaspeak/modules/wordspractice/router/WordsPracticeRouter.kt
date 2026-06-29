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
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.CollectionsKt
class WordsPracticeRouter : WordsPracticeRouterInput {
    private var xi: ,
    fun WordsPracticeRouter(activity: WeakReference<WordsPracticeActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        wordsPracticeActivity.finish()
    }
    fun openWordsIssueReportModal(contentId: Int, extendedType: String, extendedContent: String): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.WORDS, Integer.valueOf(contentId), null, extendedType, extendedContent, null, null, null, 3662, null).show(wordsPracticeActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openGrammarIssueReportModal(contentId: Int): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_EXERCISE, Integer.valueOf(contentId), null, null, null, null, null, null, 4046, null).show(wordsPracticeActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openRewardScreen(launcher: ActivityResultLauncher<Intent>, words: List<Integer>, correctAmount: Int, exercisesAmount: Int, wordsLearnedBeforePractice: Int, wordsInProgressBeforePractice: Int): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        val intent: Intent = Intent(wordsPracticeActivity, (Class<?>) WordsRewardActivity.class)
        intent.putExtra(WordsRewardActivity.WORDS_EXTRA, toIntArray(words))
        intent.putExtra(WordsRewardActivity.CORRECT_AMOUNT_EXTRA, correctAmount)
        intent.putExtra(WordsRewardActivity.EXERCISES_AMOUNT_EXTRA, exercisesAmount)
        intent.putExtra(WordsRewardActivity.WORDS_LEARNED_BEFORE_PRACTICE_EXTRA, wordsLearnedBeforePractice)
        intent.putExtra(WordsRewardActivity.WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA, wordsInProgressBeforePractice)
        try {
        launcher.launch(intent)
        } catch (Exception unused) {
    }
    fun openGrammarRewardScreen(launcher: ActivityResultLauncher<Intent>, quality: Int, nextPracticeAvailable: Boolean): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        val intent: Intent = Intent(wordsPracticeActivity, (Class<?>) GrammarRewardActivity.class)
        intent.putExtra("QUALITY_EXTRA", quality)
        intent.putExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, nextPracticeAvailable)
        try {
        launcher.launch(intent)
        } catch (Exception unused) {
    }
    fun openCantSpeakHint(): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        LockedContentHint.INSTANCE.newInstance(0, R.string.words_practice_speak_mode_skip_modal, R.string.words_practice_speak_mode_skip_modal_button).show(wordsPracticeActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        val intent: Intent = Intent(wordsPracticeActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
        intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true)
        launcher.launch(intent)
    }
    fun openTheory(theoryId: Int): Unit {
        val wordsPracticeActivity: WordsPracticeActivity = activity.get()
        if (wordsPracticeActivity != null) {
        val intent: Intent = Intent(wordsPracticeActivity, (Class<?>) GrammarTheoryActivity.class)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId)
        intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, GrammarExerciseSource.EXERCISES)
        wordsPracticeActivity.startActivity(intent)
    }
}
