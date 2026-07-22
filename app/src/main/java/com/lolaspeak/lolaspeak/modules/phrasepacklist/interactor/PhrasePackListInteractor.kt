package com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor

import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentCategory
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.modules.phrasepacklist.networking.PhrasePackListNetworkingInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.presenter.PhrasePackListPresenterInput
import com.lolaspeak.lolaspeak.modules.profile.networking.ProfileNetworkingInput
import com.lolaspeak.lolaspeak.networking.model.speak.PhrasePack
import com.lolaspeak.lolaspeak.networking.model.speak.SpeakPhrasesPacksCategory
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PhrasePackListInteractor(
    private val presenter: PhrasePackListPresenterInput,
    private val phrasePackListNetworking: PhrasePackListNetworkingInput,
    private val profileNetworking: ProfileNetworkingInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput
) : PhrasePackListInteractorInput, CoroutineScope by MainScope() {

    private var categories: List<SpeakPhrasesPacksCategory> = emptyList()
    private var phrasePacks: List<PhrasePack> = emptyList()
    private var levelFilter: String? = null
    private var categoryFilter: Int? = null
    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            val response = phrasePackListNetworking.getPhrasePacks()
            if (response != null) {
                categories = response.phrasesPacksCategories
                phrasePacks = response.phrasePacks
                withContext(Dispatchers.Main) {
                    showPhrasePacks()
                }
            } else {
                close()
            }
        }
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_PRONUNCIATION_VIEW()
        initialize()
        checkXpChange()
        checkNewAchievements()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    private fun checkNewAchievements() {
        launch(Dispatchers.IO) {
            val achievementsProgressData = profileNetworking.getAchievementsProgress()
            if (achievementsProgressData != null) {
                val earnedAwards = achievementsProgressData.completed.map { AchievementItem(it) }
                withContext(Dispatchers.Main) {
                    achievementsProgressData.currentStreak?.let { streakProgress ->
                        presenter.presentStreakDayCompleted(streakProgress)
                    }
                    for (achievement in earnedAwards) {
                        presenter.presentAchievement(achievement)
                        mixpanelAnalytics.ACHIEVEMENTS_VIEW_ACHIEVEMENT(
                            Source.PHRASE_PACK_LIST,
                            achievement.kind,
                            achievement.level
                        )
                    }
                }
            }
        }
    }

    private fun showPhrasePacks() {
        val filtered = phrasePacks.filter { pack ->
            val level = levelFilter
            val levelMatches = if (level != null) {
                pack.level == level
            } else {
                true
            }
            val category = categoryFilter
            val categoryMatches = if (category != null) {
                pack.categories.contains(category)
            } else {
                true
            }
            levelMatches && categoryMatches
        }
        val items = filtered.mapIndexed { index, pack ->
            PhrasePackListItem(pack, index)
        }
        presenter.presentPhrasePacks(items)
    }

    override fun requestPhrasePack(pack: PhrasePackListItem) {
        if (pack.available) {
            presenter.presentPhrasePack(pack.id)
        } else {
            showPaywall()
        }
    }

    private fun showPaywall() {
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null) {
            if (paywallType != PaywallType.NONE) {
                if (paywallType == PaywallType.WINBACK_OFFER) {
                    presenter.presentWinbackOffer()
                } else {
                    presenter.presentPaywall()
                }
            }
        }
    }

    override fun requestContentFilterPicker(contentFilterKind: ContentFilterKind) {
        val categoryItems = categories.map { category ->
            ContentCategory(
                categoryId = category.id.toString(),
                id = category.id.toString(),
                image = category.cover ?: "",
                title = category.title
            )
        }
        presenter.presentContentFilterPicker(
            ContentFilterRequest(contentFilterKind, categoryItems)
        )
        when (contentFilterKind) {
            ContentFilterKind.LEVEL -> mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_VIEW()
            ContentFilterKind.CATEGORY -> mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_VIEW()
        }
    }

    override fun updateContentFilter(contentFilter: ContentFilter) {
        presenter.presentContentFilter(contentFilter)
        when (contentFilter.kind) {
            ContentFilterKind.LEVEL -> {
                levelFilter = contentFilter.id
                mixpanelAnalytics.SPEAK_PRONUNCIATION_LEVEL_FILTER_APPLY(contentFilter.id)
            }
            ContentFilterKind.CATEGORY -> {
                val categoryId = try {
                    contentFilter.id.toInt()
                } catch (e: Exception) {
                    -1
                }
                categoryFilter = categoryId
                mixpanelAnalytics.SPEAK_PRONUNCIATION_TOPIC_FILTER_APPLY(categoryId)
            }
        }
        showPhrasePacks()
    }

    override fun removeContentFilters() {
        levelFilter = null
        categoryFilter = null
        mixpanelAnalytics.SPEAK_PRONUNCIATION_FILTER_RESET()
        showPhrasePacks()
    }

    override fun close() {
        presenter.close()
    }
}
