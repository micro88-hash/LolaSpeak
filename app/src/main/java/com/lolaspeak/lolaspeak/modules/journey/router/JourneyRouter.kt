package com.lolaspeak.lolaspeak.modules.journey.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal.JourneyItemTypeSettingsMode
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
import java.lang.ref.WeakReference

class JourneyRouter(
    private val fragment: WeakReference<JourneyFragment>
) : JourneyRouterInput {

    override fun openPaywall(source: Source) {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }

    override fun openPronunciation(
        launcher: ActivityResultLauncher<Intent>,
        packId: Int,
        unitId: Int?
    ) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, PronunciationActivity::class.java)
            intent.putExtra(PronunciationActivity.PACK_ID_EXTRA, packId)
            intent.putExtra(PronunciationActivity.UNIT_ID_EXTRA, unitId)
            intent.putExtra(PronunciationActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
            launcher.launch(intent)
        }
    }

    override fun openEpisode(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        unitId: Int?,
        nonPauseMode: Boolean,
        useReadAndSpeakMode: Boolean,
        improveEpisodesPronunciation: Boolean
    ) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, PracticeActivity::class.java)
            intent.putExtra(PracticeActivity.EPISODE_ID_EXTRA, episodeId)
            intent.putExtra(PracticeActivity.UNIT_ID_EXTRA, unitId)
            intent.putExtra(PracticeActivity.NON_PAUSE_MODE_EXTRA, nonPauseMode)
            intent.putExtra(PracticeActivity.USE_READ_AND_SPEAK_MODE_EXTRA, useReadAndSpeakMode)
            intent.putExtra(
                PracticeActivity.IMPROVE_EPISODES_PRONUNCIATION_EXTRA,
                improveEpisodesPronunciation
            )
            intent.putExtra(PracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
            launcher.launch(intent)
        }
    }

    override fun openEpisodeTips(
        launcher: ActivityResultLauncher<Intent>,
        episodeId: Int,
        unitId: Int?
    ) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, TipsActivity::class.java)
        intent.putExtra(TipsActivity.EPISODE_ID_EXTRA, episodeId)
        intent.putExtra(TipsActivity.UNIT_ID_EXTRA, unitId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.EPISODE_TIPS)
        launcher.launch(intent)
    }

    override fun openWatchVideo(
        launcher: ActivityResultLauncher<Intent>,
        videoId: Int,
        unitId: Int?
    ) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, TipsActivity::class.java)
        intent.putExtra(TipsActivity.TIP_ID_EXTRA, videoId)
        intent.putExtra(TipsActivity.UNIT_ID_EXTRA, unitId)
        intent.putExtra(TipsActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.JOURNEY_VIDEO)
        launcher.launch(intent)
    }

    override fun openChatPractice(
        launcher: ActivityResultLauncher<Intent>,
        chatId: Int,
        chatDifficulty: String,
        isFreeSpeaking: Boolean
    ) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, ChatPracticeActivity::class.java)
            intent.putExtra(ChatPracticeActivity.CHAT_ID_EXTRA, chatId)
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking)
            intent.putExtra(ChatPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
            launcher.launch(intent)
        }
    }

    override fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, journeyItemId: Int) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, WordsToLearnActivity::class.java)
            intent.putExtra(WordsToLearnActivity.JOURNEY_ITEM_ID_EXTRA, journeyItemId)
            launcher.launch(intent)
        }
    }

    override fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        journeyItemId: Int,
        journeyWordsType: String
    ) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, WordsPracticeActivity::class.java)
            intent.putExtra(
                WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA,
                WordsCollectionKind.DEFAULT
            )
            intent.putExtra(WordsPracticeActivity.JOURNEY_ITEM_ID_EXTRA, journeyItemId)
            intent.putExtra(WordsPracticeActivity.JOURNEY_WORDS_TYPE_EXTRA, journeyWordsType)
            intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
            launcher.launch(intent)
        }
    }

    override fun openFiveStarRateModal(
        journeyItemTypeSettingsMode: JourneyItemTypeSettingsMode,
        journeyItemType: JourneyItemType?
    ) {
        fragment.get()?.let { journeyFragment ->
            FiveStarRateModal.newInstance(
                showGratitude = true,
                journeyItemTypeSettingsMode = journeyItemTypeSettingsMode,
                journeyItemType = journeyItemType
            ).show(journeyFragment.childFragmentManager, FiveStarRateModal.TAG)
        }
    }

    override fun openFeedbackModal(dialogKind: FeedbackDialogKind, episodeId: Int, courseId: Int) {
        fragment.get()?.let { journeyFragment ->
            FeedbackFragment.newInstance(
                dialogKind,
                episodeId,
                courseId,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null
            ).show(journeyFragment.childFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openNewJourneyItemTextFeedback(feedbackData: NewJourneyItemFeedback) {
        fragment.get()?.let { journeyFragment ->
            FeedbackFragment.newInstance(
                FeedbackDialogKind.FEEDBACK_NEW_JOURNEY,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                feedbackData,
                null,
                null
            ).show(journeyFragment.childFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openUnitCompleted(
        unitNumber: Int,
        showSectionCompleted: Boolean,
        sectionNumber: Int,
        sectionName: String,
        sectionImage: String,
        sectionLessons: Int
    ) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, UnitCompletedActivity::class.java)
        intent.putExtra(UnitCompletedActivity.UNIT_NUMBER_EXTRA, unitNumber)
        intent.putExtra(UnitCompletedActivity.SHOW_SECTION_COMPLETED_EXTRA, showSectionCompleted)
        intent.putExtra(UnitCompletedActivity.SECTION_NUMBER_EXTRA, sectionNumber)
        intent.putExtra(UnitCompletedActivity.SECTION_NAME_EXTRA, sectionName)
        intent.putExtra(UnitCompletedActivity.SECTION_IMAGE_EXTRA, sectionImage)
        intent.putExtra(UnitCompletedActivity.SECTION_LESSONS_EXTRA, sectionLessons)
        fragment.get()?.startActivity(intent)
    }

    override fun openAchievement(achievement: AchievementItem) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, AchievementActivity::class.java)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        fragment.get()?.startActivity(intent)
    }

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, StreakDayCompletedActivity::class.java)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        fragment.get()?.startActivity(intent)
    }

    override fun openFutureJourneyContentHint() {
        fragment.get()?.let { journeyFragment ->
            LockedContentHint.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text,
                0
            ).show(journeyFragment.childFragmentManager, LockedContentHint.TAG)
        }
    }

    override fun openLockedJourneyContentHint() {
        fragment.get()?.let { journeyFragment ->
            val fragments = journeyFragment.childFragmentManager.fragments
            for (childFragment in fragments) {
                if (childFragment is BottomSheetDialogFragment) {
                    val dialog = childFragment.dialog
                    if (dialog?.isShowing == true) {
                        return
                    }
                }
            }
            JourneyLockedItemHint.INSTANCE.newInstance()
                .show(journeyFragment.childFragmentManager, JourneyLockedItemHint.TAG)
        }
    }

    override fun notifyFirstLoadStarted() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.firstLoadStarted()
    }

    override fun notifyFirstLoadCompleted() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.firstLoadCompleted()
    }

    override fun hideParentLoader() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.hideLoader()
    }

    override fun openProfile(scrollToStreak: Boolean) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, ProfileActivity::class.java)
            intent.putExtra(ProfileActivity.SCROLL_TO_STREAK_EXTRA, scrollToStreak)
            journeyFragment.activity?.startActivity(intent)
        }
    }

    override fun openDailyWordsWidgetModal() {
        fragment.get()?.let { journeyFragment ->
            DailyWordsWidgetModal.INSTANCE.newInstance(false)
                .show(journeyFragment.childFragmentManager, DailyWordsWidgetModal.TAG)
        }
    }

    override fun openSectionsList(launcher: ActivityResultLauncher<Intent>) {
        fragment.get()?.let { journeyFragment ->
            launcher.launch(Intent(journeyFragment.activity, JourneySectionsListActivity::class.java))
        }
    }

    override fun openJourneySettingsActivity(launcher: ActivityResultLauncher<Intent>) {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, JourneySettingsActivity::class.java)
            intent.putExtra(JourneySettingsActivity.ACTIVITY_SOURCE_EXTRA, Source.JOURNEY)
            launcher.launch(intent)
        }
    }

    override fun openLeaderboard() {
        fragment.get()?.let { journeyFragment ->
            val intent = Intent(journeyFragment.activity, LeaderboardActivity::class.java)
            journeyFragment.activity?.startActivity(intent)
        }
    }

    override fun openCompetitionStart() {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, LeaderboardUserActivity::class.java)
        intent.putExtra(LeaderboardUserActivity.IS_EDIT_MODE_EXTRA, false)
        activity.startActivity(intent)
    }

    override fun openLeaderboardResult(data: LeaderboardResultData) {
        val activity = fragment.get()?.activity ?: return
        val intent = Intent(activity, LeaderboardResultActivity::class.java)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data)
        activity.startActivity(intent)
    }

    override fun openGiftPurchaseScreen() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
