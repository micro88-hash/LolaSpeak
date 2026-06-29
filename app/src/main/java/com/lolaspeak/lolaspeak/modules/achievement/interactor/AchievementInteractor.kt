package com.lolaspeak.lolaspeak.modules.achievement.interactor

import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementKind
import com.lolaspeak.lolaspeak.modules.achievement.presenter.AchievementPresenterInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
class AchievementInteractor : AchievementInteractorInput {
    private var k: ,
    private val isNewAchievement: Boolean
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val presenter: AchievementPresenterInput
    fun AchievementInteractor(presenter: AchievementPresenterInput, mixpanelAnalytics: MixpanelAnalyticsInput, achievementItem: AchievementItem, z: Boolean): public {
        presenter = presenter
        mixpanelAnalytics = mixpanelAnalytics
        achievementItem = achievementItem
        isNewAchievement = z
    }
    fun initialize(): Unit {
        if (achievementItem == null) {
        return
        presenter.presentTitle(isNewAchievement)
        if (achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
        presenter.presentLogo(R.drawable.loscar_gold)
        presenter.presentCourseLogo(achievementItem.getImage())
        presenter.presentResult(R.string.screen_episodes_modal_episode_oscar_progress_description_completed)
        } else {
        presenter.presentLogo(achievementItem.getBigImage())
        presenter.presentKind(achievementItem.getKind())
        presenter.presentLevel(achievementItem.getLevel())
        presenter.presentResult(achievementItem.getKind(), achievementItem.getTotalAmount())
    }
    fun share(): Unit {
        val achievementItem: AchievementItem = achievementItem
        if (achievementItem == null) {
        return
        presenter.shareAchievement(achievementItem.getShareImage())
        if (achievementItem.getKind() == AchievementKind.LOSCAR_AWARDS) {
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_LOSCAR(String.valueOf(achievementItem.getCourseId()))
        } else {
        mixpanelAnalytics.ACHIEVEMENTS_SHARE_ACHIEVEMENT(achievementItem.getKind())
    }
    fun close(): Unit {
        presenter.close()
    }
}
