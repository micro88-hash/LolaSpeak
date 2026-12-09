package com.lolaspeak.lolaspeak.modules.estimatedresults.presenter

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.estimatedresults.activity.EstimatedResultsActivityInput
import com.lolaspeak.lolaspeak.modules.estimatedresults.model.EstimatedResultItem
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal
import java.lang.ref.WeakReference

class EstimatedResultsPresenter(
    private val activity: WeakReference<EstimatedResultsActivityInput>
) : EstimatedResultsPresenterInput {

    override fun presentPaywall() {
        activity.get()?.displayPaywall()
    }

    override fun closeActivity() {
        activity.get()?.closeActivity()
    }

    override fun presentEstimatedResults(practiceGoal: PracticeGoal) {
        val items = listOf(
            EstimatedResultItem(
                0,
                R.string.onboarding_estimated_results_header_week,
                1,
                "#52A4FF",
                practiceGoal.wordsOneWeek,
                R.drawable.estimated_results_week_1,
                R.plurals.common_plural_new_words_without_digits,
                R.string.onboarding_estimated_results_learn_to_meet
            ),
            EstimatedResultItem(
                1,
                R.string.onboarding_estimated_results_header_week,
                4,
                "#46FFAA",
                practiceGoal.phrasesFourWeeks,
                R.drawable.estimated_results_week_4,
                R.plurals.common_plural_new_phrases_without_digits,
                R.string.onboarding_estimated_results_learn_to_order
            ),
            EstimatedResultItem(
                2,
                R.string.onboarding_estimated_results_header_week,
                12,
                "#F389FF",
                practiceGoal.minutesTwelveWeeks,
                R.drawable.estimated_results_week_12,
                R.plurals.common_plural_minutes_of_speaking_without_digits,
                R.string.onboarding_estimated_results_learn_to_talk
            ),
            EstimatedResultItem(
                3,
                R.string.onboarding_estimated_results_header_month,
                12,
                "#D7FF19",
                0,
                R.drawable.estimated_results_month_12,
                0,
                R.string.onboarding_estimated_results_learn_to_speak
            )
        )
        activity.get()?.displayEstimatedResults(items)
    }

    override fun presentNext() {
        activity.get()?.displayNext()
    }

    override fun presentPrevious() {
        activity.get()?.displayPrevious()
    }
}
