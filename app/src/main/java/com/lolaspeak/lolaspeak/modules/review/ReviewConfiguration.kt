package com.lolaspeak.lolaspeak.modules.review

import android.app.Application
import com.lolaspeak.lolaspeak.modules.review.activity.ReviewActivity
import com.lolaspeak.lolaspeak.modules.review.interactor.ReviewInteractor
import com.lolaspeak.lolaspeak.modules.review.networking.ReviewNetworking
import com.lolaspeak.lolaspeak.modules.review.presenter.ReviewPresenter
import com.lolaspeak.lolaspeak.modules.review.router.ReviewRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.episodeinfo.EpisodeInfoData
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.downloader.DownloaderService
import com.lolaspeak.lolaspeak.services.localstorage.LocalStorageInput
import java.io.File
import java.io.Serializable
import java.lang.ref.WeakReference
object ReviewConfiguration {
    private var xi: ,
    private var reviewRouter: ReviewRouter
    private var reviewPresenter: ReviewPresenter
    private var application: Application
    private var application2: Application
    private var reviewPresenter2: ReviewPresenter
    private var reviewNetworking: ReviewNetworking
    private var mixpanelAnalytics: MixpanelAnalyticsInput
    private var localStorage: LocalStorageInput
    private var episode: EpisodeInfoData
    private var source: Source
    private var episodeMode: EpisodeMode
    private var cacheDir: File
    fun getEpisode(activity: ReviewActivity): EpisodeInfoData {
        return (EpisodeInfoData) activity.getIntent().getParcelableExtra(ReviewActivity.EPISODE_EXTRA)
    }
    fun getSource(activity: ReviewActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
    fun getEpisodeMode(activity: ReviewActivity): EpisodeMode {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(ReviewActivity.EPISODE_MODE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.EpisodeMode")
        return (EpisodeMode) serializableExtra
    }
}
