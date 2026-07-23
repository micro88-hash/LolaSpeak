package com.lolaspeak.lolaspeak.modules.speak.router

import android.app.ActivityOptions
import android.content.Intent
import android.view.View
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class SpeakRouter(
    private val fragment: WeakReference<SpeakFragment>
) : SpeakRouterInput {

    override fun openCourse(id: Int) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, EpisodesActivity::class.java)
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openPaywall(source: Source) {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }

    override fun openPhrasePack(packId: Int, isAiContent: Boolean) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, PronunciationActivity::class.java)
            intent.putExtra(PronunciationActivity.PACK_ID_EXTRA, packId)
            intent.putExtra(PronunciationActivity.IS_AI_CONTENT_EXTRA, isAiContent)
            intent.putExtra(PronunciationActivity.ACTIVITY_SOURCE_EXTRA, Source.SPEAK)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openAchievement(achievement: AchievementItem) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        activity.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, StreakDayCompletedActivity::class.java)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }

    override fun openProfile() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, ProfileActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openCourseList() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, CourseListActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openPhrasePackList() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, PhrasePackListActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openFreeSpeakingList() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, FreeSpeakingActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openReadingChats() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, ReadingChatsActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openChatPractice(
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean,
        isUserGenerated: Boolean
    ) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, ChatPracticeActivity::class.java)
            intent.putExtra(ChatPracticeActivity.CHAT_ID_EXTRA, chatId)
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking)
            intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated)
            intent.putExtra(ChatPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SPEAK)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openLeaderboardResult(data: LeaderboardResultData) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, LeaderboardResultActivity::class.java)
            intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, LanguagesActivity::class.java)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
        launcher.launch(intent)
    }

    override fun openStudyBuddy() {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, StudyBuddyActivity::class.java)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, WordsToLearnActivity::class.java)
            intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId)
            launcher.launch(intent)
        }
    }

    override fun openWordsPractice(selectedWords: List<Int>) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, WordsPracticeActivity::class.java)
            intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SPEAK)
            intent.putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, WordsCollectionKind.DEFAULT)
            intent.putExtra(WordsPracticeActivity.WORDS_TO_LEARN_EXTRA, selectedWords.toIntArray())
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, WordsPracticeActivity::class.java)
            intent.putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, WordsCollectionKind.DEFAULT)
            intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId)
            intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SPEAK)
            launcher.launch(intent)
        }
    }

    override fun openGrammarSpeaking(aiContentId: Int) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, GrammarSpeakingActivity::class.java)
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId)
            intent.putExtra(GrammarSpeakingActivity.IS_AI_CONTENT_EXTRA, true)
            speakFragment.activity?.startActivity(intent)
        }
    }

    override fun openSearchHistory(searchText: String, selectedTab: Int) {
        fragment.get()?.let { speakFragment ->
            val intent = Intent(speakFragment.activity, CustomPracticeActivity::class.java)
            if (searchText.isNotEmpty()) {
                intent.putExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA, searchText)
            }
            if (selectedTab >= 0) {
                intent.putExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, selectedTab)
            }
            val searchContainer = speakFragment.view?.findViewById<View>(R.id.searchTextContainer)
            if (searchContainer != null && speakFragment.activity != null) {
                val options = ActivityOptions.makeSceneTransitionAnimation(
                    speakFragment.requireActivity(),
                    searchContainer,
                    "search_text_container_transition"
                )
                speakFragment.activity?.startActivity(intent, options.toBundle())
            } else {
                speakFragment.activity?.startActivity(intent)
            }
        }
    }

    override fun openGiftPurchaseScreen() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
