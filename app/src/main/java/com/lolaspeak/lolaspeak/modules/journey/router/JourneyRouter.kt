package com.lolaspeak.lolaspeak.modules.journey.router

import android.app.Dialog
import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint
import com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.activity.LeaderboardActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.leaderboarduser.activity.LeaderboardUserActivity
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.practice.activity.PracticeActivity
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource
import com.lolaspeak.lolaspeak.modules.unitcompleted.activity.UnitCompletedActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
import java.util.Collection
import java.util.List
class JourneyRouter : JourneyRouterInput {
    private var k: ,
    fun JourneyRouter(fragment: WeakReference<JourneyFragment>): public {
        fragment = fragment
    }
    fun openPaywall(source: Source): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }
    fun openPronunciation(launcher: ActivityResultLauncher<Intent>, packId: Int, unitId: Integer): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) PronunciationActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("UNIT_ID_EXTRA", unitId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        launcher.launch(intent)
    }
    fun openEpisode(launcher: ActivityResultLauncher<Intent>, episodeId: Int, unitId: Integer, nonPauseMode: Boolean, useReadAndSpeakMode: Boolean, improveEpisodesPronunciation: Boolean): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) PracticeActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("UNIT_ID_EXTRA", unitId)
        intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, nonPauseMode)
        intent.putExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, useReadAndSpeakMode)
        intent.putExtra("IMPROVE_EPISODES_PRONUNCIATION_EXTRA", improveEpisodesPronunciation)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        launcher.launch(intent)
    }
    fun openEpisodeTips(launcher: ActivityResultLauncher<Intent>, episodeId: Int, unitId: Integer): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) TipsActivity.class)
        intent.putExtra("EPISODE_ID_EXTRA", episodeId)
        intent.putExtra("UNIT_ID_EXTRA", unitId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS)
        launcher.launch(intent)
    }
    fun openWatchVideo(launcher: ActivityResultLauncher<Intent>, videoId: Int, unitId: Integer): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) TipsActivity.class)
        intent.putExtra("TIP_ID_EXTRA", videoId)
        intent.putExtra("UNIT_ID_EXTRA", unitId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.JOURNEY_VIDEO)
        launcher.launch(intent)
    }
    fun openChatPractice(launcher: ActivityResultLauncher<Intent>, chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        launcher.launch(intent)
    }
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) WordsToLearnActivity.class)
        intent.putExtra("JOURNEY_ITEM_ID_EXTRA", journeyItemId)
        launcher.launch(intent)
    }
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int, journeyWordsType: String): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra("JOURNEY_ITEM_ID_EXTRA", journeyItemId)
        intent.putExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA, journeyWordsType)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        launcher.launch(intent)
    }
    fun openFiveStarRateModal(journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode, journeyItemType: JourneyItemType): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        FiveStarRateModal.INSTANCE.newInstance(true, journeyItemTypeSettingsMode, journeyItemType).show(journeyFragment.getChildFragmentManager(), FiveStarRateModal.TAG)
    }
    fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, dialogKind, Integer.valueOf(episodeId), Integer.valueOf(courseId), null, null, null, null, null, null, null, null, null, 4088, null).show(journeyFragment.getChildFragmentManager(), FeedbackFragment.TAG)
    }
    fun openNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_NEW_JOURNEY, null, null, null, null, null, null, null, null, feedbackData, null, null, 3582, null).show(journeyFragment.getChildFragmentManager(), FeedbackFragment.TAG)
    }
    fun openUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) UnitCompletedActivity.class)
        intent.putExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, unitNumber)
        intent.putExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, showSectionCompleted)
        intent.putExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, sectionNumber)
        intent.putExtra(UnitCompletedActivity.SECTION_NAME_EXTRA, sectionName)
        intent.putExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA, sectionImage)
        intent.putExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, sectionLessons)
        journeyFragment.startActivity(intent)
    }
    fun openAchievement(achievement: AchievementItem): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        journeyFragment.startActivity(intent)
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        journeyFragment.startActivity(intent)
    }
    fun openFutureJourneyContentHint(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(journeyFragment.getChildFragmentManager(), LockedContentHint.TAG)
    }
    fun openLockedJourneyContentHint(): Unit {
        Dialog dialog
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val fragments: List<Fragment> = journeyFragment.getChildFragmentManager().getFragments()
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)")
        val list: List<Fragment> = fragments
        if (!(list instanceof Collection) || !list.isEmpty()) {
        for (Fragment fragment : list) {
        if ((fragment instanceof BottomSheetDialogFragment) && (dialog = ((BottomSheetDialogFragment) fragment).getDialog()) != null && dialog.isShowing()) {
        return
        JourneyLockedItemHint.INSTANCE.newInstance().show(journeyFragment.getChildFragmentManager(), JourneyLockedItemHint.TAG)
    }
    fun notifyFirstLoadStarted(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.firstLoadStarted()
    }
    fun notifyFirstLoadCompleted(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.firstLoadCompleted()
    }
    fun hideParentLoader(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.hideLoader()
    }
    fun openProfile(scrollToStreak: Boolean): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) ProfileActivity.class)
        intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, scrollToStreak)
        val activity: FragmentActivity = journeyFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openDailyWordsWidgetModal(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        DailyWordsWidgetModal.Companion.newInstance$default(DailyWordsWidgetModal.INSTANCE, false, 1, null).show(journeyFragment.getChildFragmentManager(), DailyWordsWidgetModal.TAG)
    }
    fun openSectionsList(launcher: ActivityResultLauncher<Intent>): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        launcher.launch(Intent(journeyFragment.getActivity(), (Class<?>) JourneySectionsListActivity.class))
    }
    fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) JourneySettingsActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.JOURNEY)
        launcher.launch(intent)
    }
    fun openLeaderboard(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment != null) {
        val intent: Intent = Intent(journeyFragment.getActivity(), (Class<?>) LeaderboardActivity.class)
        val activity: FragmentActivity = journeyFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openCompetitionStart(): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) LeaderboardUserActivity.class)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
        activity.startActivity(intent)
    }
    fun openLeaderboardResult(data: LeaderboardResultData): Unit {
        FragmentActivity activity
        val journeyFragment: JourneyFragment = fragment.get()
        if (journeyFragment == null || (activity = journeyFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) LeaderboardResultActivity.class)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        activity.startActivity(intent)
    }
    fun openGiftPurchaseScreen(): Unit {
        val journeyFragment: JourneyFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (journeyFragment != null ? journeyFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
