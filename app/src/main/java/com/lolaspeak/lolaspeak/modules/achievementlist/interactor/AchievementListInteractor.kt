package com.lolaspeak.lolaspeak.modules.achievementlist.interactor

import android.os.Parcelable
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementState
import com.lolaspeak.lolaspeak.modules.achievementlist.presenter.AchievementListPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.MainScope

class AchievementListInteractor(
    private val presenter: AchievementListPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val items: List<Parcelable>
) : AchievementListInteractorInput, CoroutineScope by MainScope() {

    override fun initialize() {
        if (items.isEmpty()) {
            close()
            return
        }
        presenter.presentAchievements(
            items.map { it as AchievementItem }
        )
        val first = items.first() as AchievementItem
        if (first.kind == AchievementKind.LOSCAR_AWARDS) {
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_LOSCAR_LIST()
        } else {
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_PROGRESS_NESTED_AWARD_LIST(first.kind)
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun openAchievement(item: AchievementItem) {
        if (item.kind == AchievementKind.LOSCAR_AWARDS) {
            presenter.presentCourse(item.courseId)
            return
        }
        if (item.state == AchievementState.COMPLETED) {
            presenter.presentAchievement(item)
            mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                Source.HALL_OF_FAME_NESTED_LIST,
                item.kind,
                item.level
            )
        }
    }
}
