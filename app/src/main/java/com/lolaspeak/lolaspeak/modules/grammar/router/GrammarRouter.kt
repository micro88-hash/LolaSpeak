package com.lolaspeak.lolaspeak.modules.grammar.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import androidx.fragment.app.FragmentActivity
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.grammar.fragment.GrammarFragment
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity
import com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.GrammarExerciseSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import io.sentry.protocol.Request
import java.lang.ref.WeakReference
class GrammarRouter : GrammarRouterInput {
    private var xi: ,
    fun GrammarRouter(fragment: WeakReference<GrammarFragment>): public {
        fragment = fragment
    }
    fun openStreakDayCompleted(streakProgress: StreakProgress): Unit {
        FragmentActivity activity
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment == null || (activity = grammarFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) StreakDayCompletedActivity.class)
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
        activity.startActivity(intent)
    }
    fun openAchievement(achievementItem: AchievementItem): Unit {
        FragmentActivity activity
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment == null || (activity = grammarFragment.getActivity()) == null) {
        return
        val intent: Intent = Intent(activity, (Class<?>) AchievementActivity.class)
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievementItem)
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
        activity.startActivity(intent)
    }
    fun openLeaderboardResult(leaderboardResult: LeaderboardResultData): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        val intent: Intent = Intent(grammarFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class)
        intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, leaderboardResult)
        val activity: FragmentActivity = grammarFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openProfile(): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        val intent: Intent = Intent(grammarFragment.getActivity(), (Class<?>) ProfileActivity.class)
        val activity: FragmentActivity = grammarFragment.getActivity()
        if (activity != null) {
        activity.startActivity(intent)
    }
    fun openPaywall(source: Source): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (grammarFragment != null ? grammarFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }
    fun openGrammarTheory(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int, exerciseSource: GrammarExerciseSource): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        val intent: Intent = Intent(grammarFragment.getActivity(), (Class<?>) GrammarTheoryActivity.class)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, id)
        intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId)
        intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, exerciseSource)
        intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, true)
        launcher.launch(intent)
    }
    fun openGrammarTopic(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        val intent: Intent = Intent(grammarFragment.getActivity(), (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, id)
        intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.GRAMMAR)
        launcher.launch(intent)
    }
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, id: Int, programId: Int): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        val intent: Intent = Intent(grammarFragment.getActivity(), (Class<?>) GrammarSpeakingActivity.class)
        intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, id)
        intent.putExtra("GRAMMAR_PROGRAM_ID_EXTRA", programId)
        launcher.launch(intent)
    }
    fun openFeedbackModal(): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        if (grammarFragment != null) {
        FeedbackFragment.Companion.newInstance$default(FeedbackFragment.INSTANCE, FeedbackDialogKind.FEEDBACK_GRAMMAR, null, null, null, null, null, null, null, null, null, null, null, 4094, null).show(grammarFragment.getChildFragmentManager(), FeedbackFragment.TAG)
    }
    fun openGiftPurchaseScreen(): Unit {
        val grammarFragment: GrammarFragment = fragment.get()
        val mainActivityInput: MainActivityInput = (MainActivityInput) (grammarFragment != null ? grammarFragment.getActivity() : null)
        if (mainActivityInput == null) {
        return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
