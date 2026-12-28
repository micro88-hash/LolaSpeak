package com.lolaspeak.lolaspeak.modules.grammar.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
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
import java.lang.ref.WeakReference

class GrammarRouter(
    private val fragment: WeakReference<GrammarFragment>
) : GrammarRouterInput {

    override fun openStreakDayCompleted(streakProgress: StreakProgress) {
        fragment.get()?.let { grammarFragment ->
            grammarFragment.activity?.let { activity ->
                val intent = Intent(activity, StreakDayCompletedActivity::class.java)
                intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress)
                activity.startActivity(intent)
            }
        }
    }

    override fun openAchievement(achievementItem: AchievementItem) {
        fragment.get()?.let { grammarFragment ->
            grammarFragment.activity?.let { activity ->
                val intent = Intent(activity, AchievementActivity::class.java)
                intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievementItem)
                intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true)
                activity.startActivity(intent)
            }
        }
    }

    override fun openLeaderboardResult(leaderboardResult: LeaderboardResultData) {
        fragment.get()?.let { grammarFragment ->
            val intent = Intent(grammarFragment.activity, LeaderboardResultActivity::class.java)
            intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, leaderboardResult)
            grammarFragment.activity?.startActivity(intent)
        }
    }

    override fun openProfile() {
        fragment.get()?.let { grammarFragment ->
            val intent = Intent(grammarFragment.activity, ProfileActivity::class.java)
            grammarFragment.activity?.startActivity(intent)
        }
    }

    override fun openPaywall(source: Source) {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.paywallRequestedFromChildFragment(source)
    }

    override fun openGrammarTheory(
        launcher: ActivityResultLauncher<Intent>,
        id: Int,
        programId: Int,
        exerciseSource: GrammarExerciseSource
    ) {
        fragment.get()?.let { grammarFragment ->
            val intent = Intent(grammarFragment.activity, GrammarTheoryActivity::class.java)
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_THEORY_ID_EXTRA, id)
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_PROGRAM_ID_EXTRA, programId)
            intent.putExtra(GrammarTheoryActivity.GRAMMAR_EXERCISE_SOURCE_EXTRA, exerciseSource)
            intent.putExtra(GrammarTheoryActivity.SHOW_NEXT_BUTTON_EXTRA, true)
            launcher.launch(intent)
        }
    }

    override fun openGrammarTopic(
        launcher: ActivityResultLauncher<Intent>,
        id: Int,
        programId: Int
    ) {
        fragment.get()?.let { grammarFragment ->
            val intent = Intent(grammarFragment.activity, WordsPracticeActivity::class.java)
            intent.putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, WordsCollectionKind.DEFAULT)
            intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, id)
            intent.putExtra(WordsPracticeActivity.GRAMMAR_PROGRAM_ID_EXTRA, programId)
            intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.GRAMMAR)
            launcher.launch(intent)
        }
    }

    override fun openGrammarSpeaking(
        launcher: ActivityResultLauncher<Intent>,
        id: Int,
        programId: Int
    ) {
        fragment.get()?.let { grammarFragment ->
            val intent = Intent(grammarFragment.activity, GrammarSpeakingActivity::class.java)
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, id)
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_PROGRAM_ID_EXTRA, programId)
            launcher.launch(intent)
        }
    }

    override fun openFeedbackModal() {
        fragment.get()?.let { grammarFragment ->
            FeedbackFragment.newInstance(FeedbackDialogKind.FEEDBACK_GRAMMAR)
                .show(grammarFragment.childFragmentManager, FeedbackFragment.TAG)
        }
    }

    override fun openGiftPurchaseScreen() {
        val mainActivityInput = fragment.get()?.activity as? MainActivityInput ?: return
        mainActivityInput.giftPurchaseRequestedFromChildFragment()
    }
}
