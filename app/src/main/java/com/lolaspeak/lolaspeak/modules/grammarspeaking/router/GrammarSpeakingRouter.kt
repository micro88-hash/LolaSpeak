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

class GrammarSpeakingRouter(
    private val activity: WeakReference<GrammarSpeakingActivity>
) : GrammarSpeakingRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, LanguagesActivity::class.java)
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
            intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true)
            launcher.launch(intent)
        }
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, WordsCollectionListActivity::class.java)
            intent.putExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA, Source.CHATS)
            launcher.launch(intent)
        }
    }

    override fun openFavoritesScreen(
        phraseText: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, FavoritesAddActivity::class.java)
            intent.putExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA, phraseText)
            intent.putExtra(
                FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA,
                FavoritesWordsAddedSource.GRAMMAR
            )
            intent.putExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
            intent.putExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, wordsUserPackId)
            grammarSpeakingActivity.startActivity(intent)
        }
    }

    override fun openRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        nextPracticeAvailable: Boolean
    ) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, GrammarRewardActivity::class.java)
            intent.putExtra(GrammarRewardActivity.QUALITY_EXTRA, quality)
            intent.putExtra(
                GrammarRewardActivity.NEXT_PRACTICE_AVAILABLE_EXTRA,
                nextPracticeAvailable
            )
            try {
                launcher.launch(intent)
            } catch (_: Exception) {
            }
        }
    }

    override fun openGrammar(
        sentence: String,
        targetSentence: String,
        grammarTask: String,
        assignmentText: String
    ) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, GrammarDetailsActivity::class.java)
            intent.putExtra(GrammarDetailsActivity.ACTIVITY_SOURCE_EXTRA, Source.GRAMMAR)
            intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, sentence)
            intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, targetSentence)
            intent.putExtra(GrammarDetailsActivity.GRAMMAR_TASK, grammarTask)
            intent.putExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT, assignmentText)
            grammarSpeakingActivity.startActivity(intent)
        }
    }

    override fun openIssueReportModal(grammarSpeakingId: Int) {
        activity.get()?.let { grammarSpeakingActivity ->
            FeedbackFragment.newInstance(
                FeedbackDialogKind.REPORT,
                contentType = IssueReportSource.GRAMMAR_SPEAKING,
                contentId = grammarSpeakingId
            ).show(grammarSpeakingActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openTheory(theoryId: Int, isAiContent: Boolean) {
        activity.get()?.let { grammarSpeakingActivity ->
            val intent = Intent(grammarSpeakingActivity, GrammarTheoryActivity::class.java)
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, theoryId)
            intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, false)
            intent.putExtra(GrammarTheoryActivity.IS_AI_CONTENT_EXTRA, isAiContent)
            intent.putExtra(
                GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA,
                GrammarExerciseSource.SPEAKING
            )
            grammarSpeakingActivity.startActivity(intent)
        }
    }
}
