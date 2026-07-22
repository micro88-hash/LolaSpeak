package com.lolaspeak.lolaspeak.modules.chatpractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource
import com.lolaspeak.lolaspeak.modules.freespeakingreward.activity.FreeSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.guidedspeakingreward.activity.GuidedSpeakingRewardActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.readingchatreward.activity.ReadingChatRewardActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class ChatPracticeRouter(
    private val activity: WeakReference<ChatPracticeActivity>,
) : ChatPracticeRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openReadingChatRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        quality: Int,
        chatId: Int,
        challengeId: Int?,
        showGuidedSpeakingButton: Boolean
    ) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, ReadingChatRewardActivity::class.java)
            intent.putExtra(ReadingChatRewardActivity.QUALITY_EXTRA, quality)
            intent.putExtra(ReadingChatRewardActivity.CHAT_ID_EXTRA, chatId)
            intent.putExtra(ReadingChatRewardActivity.CHALLENGE_ID_EXTRA, showGuidedSpeakingButton)
            if (challengeId != null) {
                intent.putExtra(ReadingChatRewardActivity.CHALLENGE_ID_EXTRA, challengeId)
            }
            launcher.launch(intent)
        }
    }

    override fun openFreeSpeakingRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        score: Int,
        totalTasks: Int,
        completedTasks: Int,
        wordsSpoken: Int,
        nativeness: Int,
        level: String,
        available: Boolean
    ) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, FreeSpeakingRewardActivity::class.java)
            intent.putExtra(FreeSpeakingRewardActivity.SCORE_EXTRA, score)
            intent.putExtra(FreeSpeakingRewardActivity.TOTAL_TASKS_EXTRA, totalTasks)
            intent.putExtra(FreeSpeakingRewardActivity.COMPLETED_TASKS_EXTRA, completedTasks)
            intent.putExtra(FreeSpeakingRewardActivity.WORDS_SPOKEN_EXTRA, wordsSpoken)
            intent.putExtra(FreeSpeakingRewardActivity.NATIVENESS_EXTRA, nativeness)
            intent.putExtra(FreeSpeakingRewardActivity.LEVEL_EXTRA, level)
            intent.putExtra(FreeSpeakingRewardActivity.AVAILABLE_EXTRA, available)
            launcher.launch(intent)
        }
    }

    override fun openGuidedSpeakingRewardScreen(
        launcher: ActivityResultLauncher<Intent>,
        score: Int,
        phrasesCount: Int,
        correctMeaning: Int,
        correctGrammar: Int
    ) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, GuidedSpeakingRewardActivity::class.java)
            intent.putExtra(GuidedSpeakingRewardActivity.SCORE_EXTRA, score)
            intent.putExtra(GuidedSpeakingRewardActivity.PHRASES_COUNT_EXTRA, phrasesCount)
            intent.putExtra(GuidedSpeakingRewardActivity.CORRECT_MEANING_EXTRA, correctMeaning)
            intent.putExtra(GuidedSpeakingRewardActivity.CORRECT_GRAMMAR_EXTRA, correctGrammar)
            launcher.launch(intent)
        }
    }

    override fun openIssueReportModal(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean) {
        activity.get()?.let { chatPracticeActivity ->
            FeedbackFragment.newInstance(
                FeedbackDialogKind.REPORT,
                null,
                null,
                null,
                if (isFreeSpeaking) IssueReportSource.FREE_SPEAKING else IssueReportSource.CHATS,
                chatId,
                chatDifficulty,
                null,
                null,
                null,
                null,
                null,
            ).show(chatPracticeActivity.supportFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openWatchVideo(watchVideoId: Int, showFavorites: Boolean) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, TipsActivity::class.java)
            intent.putExtra(TipsActivity.TIP_ID_EXTRA, watchVideoId)
            intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.CHATS)
            intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.WATCH_VIDEO)
            intent.putExtra(TipsActivity.SHOW_FAVORITES_EXTRA, showFavorites)
            chatPracticeActivity.startActivity(intent)
        }
    }

    override fun openFavoritesScreen(
        phraseId: Int,
        phraseText: String,
        translation: String,
        chatDifficulty: String,
        topicId: Int,
        speakerName: String,
        wordsCollectionKind: WordsCollectionKind,
        wordsUserPackId: Int
    ) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, FavoritesAddActivity::class.java)
            intent.putExtra(FavoritesAddActivity.PHRASE_ID_EXTRA, phraseId)
            intent.putExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA, phraseText)
            intent.putExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA, translation)
            intent.putExtra(FavoritesAddActivity.ENGLISH_LEVEL_EXTRA, chatDifficulty)
            intent.putExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA, FavoritesWordsAddedSource.CHAT)
            intent.putExtra(FavoritesAddActivity.TOPIC_ID_EXTRA, topicId)
            intent.putExtra(FavoritesAddActivity.SPEAKER_NAME_EXTRA, speakerName)
            intent.putExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA, wordsCollectionKind)
            intent.putExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, wordsUserPackId)
            chatPracticeActivity.startActivity(intent)
        }
    }

    override fun openGrammarSuggestions(
        recognizedText: String,
        correctedText: String,
        mistakeIndices: List<WordIndex>,
        improvedIndices: List<WordIndex>
    ) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, GrammarDetailsActivity::class.java)
            intent.putExtra(GrammarDetailsActivity.ACTIVITY_SOURCE_EXTRA, Source.CHATS)
            intent.putExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA, recognizedText)
            intent.putExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA, correctedText)
            intent.putParcelableArrayListExtra(
                GrammarDetailsActivity.MISTAKE_INDICES_EXTRA,
                ArrayList(mistakeIndices),
            )
            intent.putParcelableArrayListExtra(
                GrammarDetailsActivity.IMPROVED_INDICES_EXTRA,
                ArrayList(improvedIndices),
            )
            chatPracticeActivity.startActivity(intent)
        }
    }

    override fun openWordsCollectionSelector(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, WordsCollectionListActivity::class.java)
            intent.putExtra(WordsCollectionListActivity.ACTIVITY_SOURCE_EXTRA, Source.CHATS)
            launcher.launch(intent)
        }
    }

    override fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>) {
        activity.get()?.let { chatPracticeActivity ->
            val intent = Intent(chatPracticeActivity, LanguagesActivity::class.java)
            intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
            intent.putExtra(LanguagesActivity.SHOW_SKIP_EXTRA, true)
            launcher.launch(intent)
        }
    }
}
