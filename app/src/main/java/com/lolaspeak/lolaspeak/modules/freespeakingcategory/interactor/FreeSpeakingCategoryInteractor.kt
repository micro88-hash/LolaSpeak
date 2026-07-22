package com.lolaspeak.lolaspeak.modules.freespeakingcategory.interactor

import com.lolaspeak.lolaspeak.modules.freespeakingcategory.model.FreeSpeakingCategoryTopicItem
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.networking.FreeSpeakingCategoryNetworkingInput
import com.lolaspeak.lolaspeak.modules.freespeakingcategory.presenter.FreeSpeakingCategoryPresenterInput
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.leaderboard.LeaderboardMyXpServiceInput
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import com.lolaspeak.lolaspeak.services.paywall.PaywallServiceInput
import com.lolaspeak.lolaspeak.services.user.User
import com.lolaspeak.lolaspeak.services.user.UserInput
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FreeSpeakingCategoryInteractor(
    private val presenter: FreeSpeakingCategoryPresenterInput,
    private val topicsNetworking: FreeSpeakingCategoryNetworkingInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val localStorage: LocalStorageInput,
    private val paywallService: PaywallServiceInput,
    private val leaderboardMyXpService: LeaderboardMyXpServiceInput,
    private val categoryId: Int,
    private val categoryName: String,
    private val categoryImage: String,
    private val isMyTopics: Boolean
) : FreeSpeakingCategoryInteractorInput, CoroutineScope by MainScope() {

    private val user: UserInput = User()
    private var completedTopicsCount: Int = -1
    private var selectedFreeSpeakingTopicId: Int = 0
    private var initializationJob: Job? = null

    private fun initialize() {
        initializationJob?.cancel()
        initializationJob = launch(Dispatchers.IO) {
            if (isMyTopics) {
                val generatedAiChatListDeferred = async {
                    topicsNetworking.getGeneratedAiChatList()
                }
                val subscriptionDataDeferred = async {
                    paywallService.getSubscriptionData()
                }
                val generatedAiChatListResponse = generatedAiChatListDeferred.await()
                val subscriptionData = subscriptionDataDeferred.await()
                if (generatedAiChatListResponse != null) {
                    val items = generatedAiChatListResponse.data.map { chat ->
                        FreeSpeakingCategoryTopicItem(chat, subscriptionData.isSubscribed)
                    }
                    withContext(Dispatchers.Main) {
                        presenter.presentMyTopicsList(items)
                        presenter.presentLoaderState(false)
                    }
                } else {
                    close()
                }
            } else {
                if (categoryId != 0) {
                    val topicsResponseDeferred = async {
                        topicsNetworking.getFreeSpeakingTopics(categoryId)
                    }
                    val subscriptionDataDeferred = async {
                        paywallService.getSubscriptionData()
                    }
                    val topicsResponse = topicsResponseDeferred.await()
                    val subscriptionData = subscriptionDataDeferred.await()
                    if (topicsResponse != null) {
                        val items = topicsResponse.data.map { topic ->
                            FreeSpeakingCategoryTopicItem(topic, subscriptionData.isSubscribed)
                        }
                        withContext(Dispatchers.Main) {
                            presenter.presentTopicsList(categoryImage, categoryName, items)
                            presenter.presentLoaderState(false)
                        }
                        val completedCount = topicsResponse.data.count { topic ->
                            topic.progress?.completed == true
                        }
                        if (!localStorage.getFreeSpeakingFeedbackShown(user.id) &&
                            completedTopicsCount == 0 &&
                            completedCount == 1
                        ) {
                            localStorage.setFreeSpeakingFeedbackShown(user.id, true)
                            presenter.presentFeedbackModal(selectedFreeSpeakingTopicId)
                        }
                        completedTopicsCount = completedCount
                    } else {
                        close()
                    }
                } else {
                    close()
                }
            }
        }
    }

    override fun close() {
        presenter.close()
    }

    override fun onResume() {
        mixpanelAnalytics.SPEAK_AI_CHATS_TOPIC_VIEW(categoryId)
        initialize()
        checkXpChange()
    }

    private fun checkXpChange() {
        launch(Dispatchers.IO) {
            leaderboardMyXpService.checkXpChange()
        }
    }

    override fun requestTopic(item: FreeSpeakingCategoryTopicItem) {
        selectedFreeSpeakingTopicId = item.id
        if (item.available) {
            presenter.presentTopic(
                item.id,
                localStorage.selectedChatDifficulty.toString(),
                isMyTopics
            )
            return
        }
        val paywallType = paywallService.getCurrentPaywallInfo()?.paywallType
        if (paywallType != null && paywallType != PaywallType.NONE) {
            if (paywallType == PaywallType.WINBACK_OFFER) {
                presenter.presentWinbackOffer()
                return
            }
            presenter.presentPaywall()
        }
    }
}
