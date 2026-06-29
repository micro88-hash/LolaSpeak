package com.lolaspeak.lolaspeak.modules.favoritesadd

import android.app.Application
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
import java.io.Serializable
import java.lang.ref.WeakReference
object FavoritesAddConfigurator {
    private var xi: ,
    private var favoritesAddRouter: FavoritesAddRouter
    private var favoritesAddPresenter: FavoritesAddPresenter
    private var application: Application
    private var application2: Application
    fun getPhraseText(activity: FavoritesAddActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PHRASE_TEXT_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPhraseTranslation(activity: FavoritesAddActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FavoritesAddActivity.PHRASE_TRANSLATION_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPhraseId(activity: FavoritesAddActivity): Integer {
        val intExtra: Int = activity.getIntent().getIntExtra("PHRASE_ID_EXTRA", 0)
        if (intExtra <= 0) {
        return null
        return Integer.valueOf(intExtra)
    }
    fun getEnglishLevel(activity: FavoritesAddActivity): String {
        return activity.getIntent().getStringExtra(FavoritesAddActivity.ENGLISH_LEVEL_EXTRA)
    }
    fun getWordsAddedSource(activity: FavoritesAddActivity): FavoritesWordsAddedSource {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra(FavoritesAddActivity.WORDS_ADDED_SOURCE_EXTRA)
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource")
        return (FavoritesWordsAddedSource) serializableExtra
    }
    fun getTopicId(activity: FavoritesAddActivity): Int {
        return activity.getIntent().getIntExtra(FavoritesAddActivity.TOPIC_ID_EXTRA, -1)
    }
    fun getSpeakerName(activity: FavoritesAddActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FavoritesAddActivity.SPEAKER_NAME_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPackId(activity: FavoritesAddActivity): Int {
        return activity.getIntent().getIntExtra(FavoritesAddActivity.PRONUNCIATION_PACK_ID_EXTRA, -1)
    }
    fun getEpisodeId(activity: FavoritesAddActivity): Int {
        return activity.getIntent().getIntExtra("EPISODE_ID_EXTRA", -1)
    }
    fun getCourseName(activity: FavoritesAddActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(FavoritesAddActivity.COURSE_NAME_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getTipId(activity: FavoritesAddActivity): Int {
        return activity.getIntent().getIntExtra("TIP_ID_EXTRA", -1)
    }
    fun getWordsCollectionKind(activity: FavoritesAddActivity): WordsCollectionKind {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind")
        return (WordsCollectionKind) serializableExtra
    }
    fun getWordsUserPackIdExtra(activity: FavoritesAddActivity): Int {
        return activity.getIntent().getIntExtra("WORDS_USER_PACK_ID_EXTRA", -1)
    }
}
