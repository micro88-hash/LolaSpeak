package com.lolaspeak.lolaspeak.modules.pronunciationdetails

import android.app.Application
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
object PronunciationDetailsConfigurator {
    private var xi: ,
    private var pronunciationDetailsRouter: PronunciationDetailsRouter
    private var pronunciationDetailsPresenter: PronunciationDetailsPresenter
    private var application: Application
    fun getPhraseText(activity: PronunciationDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra("PHRASE_TEXT_EXTRA")
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPhraseId(activity: PronunciationDetailsActivity): Int {
        return activity.getIntent().getIntExtra("PHRASE_ID_EXTRA", -1)
    }
    fun getPhraseTranscription(activity: PronunciationDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getPronunciationResults(activity: PronunciationDetailsActivity): List<Float> {
        List<Float> list
        val floatArrayExtra: Array<Float> = activity.getIntent().getFloatArrayExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA)
        return (floatArrayExtra == null || (list = toList(floatArrayExtra)) == null) ? emptyList() : list
    }
    fun getSensitivity(activity: PronunciationDetailsActivity): Int {
        return activity.getIntent().getIntExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, -1)
    }
    fun getTranscriptionElements(activity: PronunciationDetailsActivity): List<TranscriptionElement> {
        val parcelableArrayListExtra: ArrayList = activity.getIntent().getParcelableArrayListExtra(PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA)
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : emptyList()
    }
}
