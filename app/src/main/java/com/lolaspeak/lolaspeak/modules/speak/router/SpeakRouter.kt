package com.lolaspeak.lolaspeak.modules.speak.router

import android.app.ActivityOptions
import android.content.Intent
import android.view.View
import androidx.activity.result.ActivityResultLauncher
import androidx.fragment.app.FragmentActivity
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
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.CollectionsKt
class SpeakRouter : SpeakRouterInput {
    private var k: ,
    fun SpeakRouter(fragment: WeakReference<SpeakFragment>): public {
        fragment = fragment
    }
    fun openCourse(id: Int): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) EpisodesActivity.class)
        intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openPaywall(source: Source): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (speakFragment != null ? speakFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }
    fun openPhrasePack(packId: Int, isAiContent: Boolean): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) PronunciationActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("IS_AI_CONTENT_EXTRA", isAiContent)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem): Unit {
        FragmentActivity activity
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        activity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        FragmentActivity activity
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }
    fun openProfile(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) ProfileActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openCourseList(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) CourseListActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openPhrasePackList(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) PhrasePackListActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openFreeSpeakingList(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) FreeSpeakingActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openReadingChats(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) ReadingChatsActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking)
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openLeaderboardResult(data: LeaderboardResultData): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openLanguagesScreen(launcher: ActivityResultLauncher<Intent>): Unit {
        FragmentActivity activity
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) LanguagesActivity.class)
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE)
        launcher.launch(intent)
    }
    fun openStudyBuddy(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) StudyBuddyActivity.class)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) WordsToLearnActivity.class)
        intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId)
        launcher.launch(intent)
    }
    fun openWordsPractice(selectedWords: List<Integer>): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(selectedWords))
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK)
        launcher.launch(intent)
    }
    fun openGrammarSpeaking(aiContentId: Int): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) GrammarSpeakingActivity.class)
        intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId)
        intent.putExtra("IS_AI_CONTENT_EXTRA", true)
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openSearchHistory(searchText: String, selectedTab: Int): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        if (speakFragment != null) {
        val intent: Intent = Intent(speakFragment.getActivity(), (Class<?>) CustomPracticeActivity.class)
        if (searchText.length() > 0) {
        intent.putExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA, searchText)
        if (selectedTab >= 0) {
        intent.putExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, selectedTab)
        val view: View = speakFragment.getView()
        val findViewById: View = view != null ? view.findViewById(R.id.searchTextContainer) : null
        if (findViewById != null && speakFragment.getActivity() != null) {
        val makeSceneTransitionAnimation: ActivityOptions = ActivityOptions.makeSceneTransitionAnimation(speakFragment.requireActivity(), findViewById, "search_text_container_transition")
        val activity: FragmentActivity = speakFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent, makeSceneTransitionAnimation.toBundle())
        return
        return
        val activity2: FragmentActivity = speakFragment.getActivity()
        if (activity2 != null) {
        activity2.startActivity(intent)
    }
    fun openGiftPurchaseScreen(): Unit {
        val speakFragment: SpeakFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (speakFragment != null ? speakFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
