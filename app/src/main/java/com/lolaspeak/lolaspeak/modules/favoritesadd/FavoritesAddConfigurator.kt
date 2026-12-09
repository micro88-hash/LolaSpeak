package com.lolaspeak.lolaspeak.modules.favoritesadd

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity
import com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractor
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking
import com.lolaspeak.lolaspeak.modules.favoritesadd.presenter.FavoritesAddPresenter
import com.lolaspeak.lolaspeak.modules.favoritesadd.router.FavoritesAddRouter
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.networking.WordsListNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.services.analytics.internal_v2.InternalAnalyticsV2
import java.lang.ref.WeakReference

object FavoritesAddConfigurator {
    fun configure(activity: FavoritesAddActivity) {
        val favoritesAddRouter = FavoritesAddRouter(WeakReference(activity))
        val favoritesAddPresenter = FavoritesAddPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            FavoritesAddInteractor(
                favoritesAddPresenter,
                FavoritesAddNetworking(NetworkApi.INSTANCE.service),
                WordsListNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                InternalAnalyticsV2(WeakReference(activity)),
                getPhraseText(activity),
                getPhraseTranslation(activity),
                getPhraseId(activity),
                getEnglishLevel(activity),
                getWordsAddedSource(activity),
                getTopicId(activity),
                getSpeakerName(activity),
                getPackId(activity),
                getEpisodeId(activity),
                getCourseName(activity),
                getTipId(activity),
                getWordsCollectionKind(activity),
                getWordsUserPackIdExtra(activity)
            ),
            favoritesAddRouter
        )
    }

    private fun getPhraseText(activity: FavoritesAddActivity): String {
        return activity.intent.getStringExtra(FavoritesAddActivity.PHRASE_TEXT_EXTRA) ?: ""
    }

    private fun getPhraseTranslation(activity: FavoritesAddActivity): String {
        return activity.intent.getStringExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA) ?: ""
    }

    private fun getPhraseId(activity: FavoritesAddActivity): Int? {
        val intExtra = activity.intent.getIntExtra(FavoritesAddActivity.PHRASE_ID_EXTRA, 0)
        return if (intExtra <= 0) null else intExtra
    }

    private fun getEnglishLevel(activity: FavoritesAddActivity): String? {
        return activity.intent.getStringExtra(FavoritesAddActivity.ENGLISH_LEVEL_EXTRA)
    }

    private fun getWordsAddedSource(activity: FavoritesAddActivity): FavoritesWordsAddedSource {
        return activity.intent.getSerializableExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA) as FavoritesWordsAddedSource
    }

    private fun getTopicId(activity: FavoritesAddActivity): Int {
        return activity.intent.getIntExtra(FavoritesAddActivity.TOPIC_ID_EXTRA, -1)
    }

    private fun getSpeakerName(activity: FavoritesAddActivity): String {
        return activity.intent.getStringExtra(FavoritesAddActivity.SPEAKER_NAME_EXTRA) ?: ""
    }

    private fun getPackId(activity: FavoritesAddActivity): Int {
        return activity.intent.getIntExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, -1)
    }

    private fun getEpisodeId(activity: FavoritesAddActivity): Int {
        return activity.intent.getIntExtra(FavoritesAddActivity.EPISODE_ID_EXTRA, -1)
    }

    private fun getCourseName(activity: FavoritesAddActivity): String {
        return activity.intent.getStringExtra(FavoritesAddActivity.COURSE_NAME_EXTRA) ?: ""
    }

    private fun getTipId(activity: FavoritesAddActivity): Int {
        return activity.intent.getIntExtra(FavoritesAddActivity.TIP_ID_EXTRA, -1)
    }

    private fun getWordsCollectionKind(activity: FavoritesAddActivity): WordsCollectionKind {
        return activity.intent.getSerializableExtra(FavoritesAddActivity.WORDS_COLLECTION_KIND_EXTRA) as WordsCollectionKind
    }

    private fun getWordsUserPackIdExtra(activity: FavoritesAddActivity): Int {
        return activity.intent.getIntExtra(FavoritesAddActivity.WORDS_USER_PACK_ID_EXTRA, -1)
    }
}
