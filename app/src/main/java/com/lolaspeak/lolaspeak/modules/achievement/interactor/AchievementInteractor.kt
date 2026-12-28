package com.lolaspeak.lolaspeak.modules.achievement.interactor

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class AchievementInteractor(
    private val presenter: AchievementPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val achievementItem: AchievementItem?,
    private val isNewAchievement: Boolean
) : AchievementInteractorInput {

    override fun initialize() {
        if (achievementItem == null) {
            return
        }
        presenter.presentTitle(isNewAchievement)
        if (achievementItem.kind == AchievementKind.LOSCAR_AWARDS) {
            presenter.presentLogo(R.drawable.loscar_gold)
            presenter.presentCourseLogo(achievementItem.image)
            presenter.presentResult(R.string.screen_episodes_modal_episode_oscar_progress_description_completed)
            return
        }
        presenter.presentLogo(achievementItem.bigImage)
        presenter.presentKind(achievementItem.kind)
        presenter.presentLevel(achievementItem.level)
        presenter.presentResult(achievementItem.kind, achievementItem.totalAmount)
    }

    override fun share() {
        if (achievementItem == null) {
            return
        }
        presenter.shareAchievement(achievementItem.shareImage)
        if (achievementItem.kind == AchievementKind.LOSCAR_AWARDS) {
            mixpanelAnalytics.ACHIEVEMENTS_SHARE_LOSCAR(achievementItem.courseId.toString())
            return
        }
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(achievementItem.kind)
    }

    override fun close() {
        presenter.close()
    }
}
