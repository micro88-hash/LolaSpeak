package com.lolaspeak.lolaspeak.modules.grammarspeaking.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivity
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference
class GrammarSpeakingRouter : GrammarSpeakingRouterInput {
    private var xi: ,
    fun GrammarSpeakingRouter(activity: WeakReference<GrammarSpeakingActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        grammarSpeakingActivity.finish()
    }
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
        intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true)
        launcher.launch(intent)
    }
    fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.CHATS)
        launcher.launch(intent)
    }
    fun openFavoritesScreen(phraseText: String, wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) FavoritesAddActivity.class)
        intent.putExtra("PHRASE_TEXT_EXTRA", phraseText)
        intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.GRAMMAR)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_USER_PACK_ID_EXTRA", wordsUserPackId)
        grammarSpeakingActivity.startActivity(intent)
    }
    fun openRewardScreen(launcher: ActivityResultLauncher<Intent>, quality: Int, nextPracticeAvailable: Boolean): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) GrammarRewardActivity.class)
        intent.putExtra("QUALITY_EXTRA", quality)
        intent.putExtra(GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA, nextPracticeAvailable)
        try {
        launcher.launch(intent)
        } catch (Exception unused) {
    }
    fun openGrammar(sentence: String, targetSentence: String, grammarTask: String, assignmentText: String): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) GrammarDetailsActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR)
        intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, sentence)
        intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, targetSentence)
        intent.putExtra(GrammarDetailsActivity.GRAMMAR_TASK, grammarTask)
        intent.putExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT, assignmentText)
        grammarSpeakingActivity.startActivity(intent)
    }
    fun openIssueReportModal(grammarSpeakingId: Int): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.REPORT, null, null, null, IssueReportSource.GRAMMAR_SPEAKING, Integer.valueOf(grammarSpeakingId), null, null, null, null, null, null, 4046, null).show(grammarSpeakingActivity.getSupportFragmentManager(), FeedbackFragment.TAG)
    }
    fun openTheory(theoryId: Int, isAiContent: Boolean): Unit {
        val grammarSpeakingActivity: GrammarSpeakingActivity = activity.get()
        if (grammarSpeakingActivity != null) {
        val intent: Intent = Intent(grammarSpeakingActivity, (Class<?>) GrammarTheoryActivity.class)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId)
        intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
        intent.putExtra("IS_AI_CONTENT_EXTRA", isAiContent)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, GrammarExerciseSource.SPEAKING)
        grammarSpeakingActivity.startActivity(intent)
    }
}
