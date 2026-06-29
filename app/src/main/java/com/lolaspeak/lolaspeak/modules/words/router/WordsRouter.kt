package com.lolaspeak.lolaspeak.modules.words.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordscollectiondata.activity.WordsCollectionDataActivity
import com.lolaspeak.lolaspeak.modules.wordscollectionlist.activity.WordsCollectionListActivity
import com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.List
import kotlin.collections.CollectionsKt
class WordsRouter : WordsRouterInput {
    private var k: ,
    fun WordsRouter(fragment: WeakReference<WordsFragment>): public {
        fragment = fragment
    }
    fun openProfile(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) ProfileActivity.class)
        val activity: FragmentActivity = wordsFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem, isNew: Boolean): Unit {
        FragmentActivity activity
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment == null || (activity = wordsFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, isNew)
        activity.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        FragmentActivity activity
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment == null || (activity = wordsFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }
    fun openPaywall(source: Source): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (wordsFragment != null ? wordsFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }
    fun openWordsList(wordsCollectionKind: WordsCollectionKind, packId: Int, packTitle: String, packCover: String, packEmoji: String, difficulty: String, wordsCount: Int): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) WordsListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("PACK_TITLE_EXTRA", packTitle)
        intent.putExtra(WordsListActivity.PACK_ICON_EXTRA, packCover)
        intent.putExtra("PACK_EMOJI_EXTRA", packEmoji)
        intent.putExtra("DIFFICULTY_EXTRA", difficulty)
        intent.putExtra("WORDS_COUNT_EXTRA", wordsCount)
        val activity: FragmentActivity = wordsFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, useWordFromWidget: Boolean): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) WordsToLearnActivity.class)
        intent.putExtra(WordsToLearnActivity.USE_WORD_FROM_WIDGET_EXTRA, useWordFromWidget)
        launcher.launch(intent)
    }
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, difficulty: String, wordsCount: Int): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", wordsCollectionKind)
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(selectedWords))
        intent.putExtra("DIFFICULTY_EXTRA", difficulty)
        intent.putExtra("WORDS_COUNT_EXTRA", wordsCount)
        launcher.launch(intent)
    }
    fun openFiveStarRateModal(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        FiveStarRateModal.INSTANCE.newInstance(true, FiveStarRateModal.JourneyItemTypeSettingsMode.HIDDEN, null).show(wordsFragment.getChildFragmentManager(), FiveStarRateModal.TAG)
    }
    fun openFirstWordsFeedbackModal(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_WORDS, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(wordsFragment.getParentFragmentManager(), FeedbackFragment.TAG)
    }
    fun openLanguageTest(launcher: ActivityResultLauncher<Intent>, startPracticeAfter: Boolean): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) LanguageTestActivity.class)
        intent.putExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, startPracticeAfter)
        intent.putExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, true)
        launcher.launch(intent)
    }
    fun openDailyWordsWidgetModal(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(wordsFragment.getChildFragmentManager(), DailyWordsWidgetModal.TAG)
    }
    fun openWordsCollectionList(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) WordsCollectionListActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.WORDS)
        val activity: FragmentActivity = wordsFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openWordsCollectionAdd(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) WordsCollectionDataActivity.class)
        val activity: FragmentActivity = wordsFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openLeaderboardResult(data: LeaderboardResultData): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        if (wordsFragment != null) {
        val intent: Intent = Intent(wordsFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        val activity: FragmentActivity = wordsFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openGiftPurchaseScreen(): Unit {
        val wordsFragment: WordsFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (wordsFragment != null ? wordsFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
