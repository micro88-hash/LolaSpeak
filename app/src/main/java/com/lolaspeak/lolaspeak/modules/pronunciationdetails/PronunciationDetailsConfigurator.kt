package com.lolaspeak.lolaspeak.modules.pronunciationdetails

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworking
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractor
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenter
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouter
import com.lolaspeak.lolaspeak.networking.NetworkApi
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import java.lang.ref.WeakReference

object PronunciationDetailsConfigurator {
    fun configure(activity: PronunciationDetailsActivity) {
        val pronunciationDetailsRouter = PronunciationDetailsRouter(WeakReference(activity))
        val pronunciationDetailsPresenter = PronunciationDetailsPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            PronunciationDetailsInteractor(
                pronunciationDetailsPresenter,
                FavoritesAddNetworking(NetworkApi.INSTANCE.service),
                application.mixpanelAnalytics,
                getPhraseText(activity),
                getPhraseId(activity),
                getPhraseTranscription(activity),
                getPronunciationResults(activity),
                getSensitivity(activity),
                getTranscriptionElements(activity)
            ),
            pronunciationDetailsRouter
        )
    }

    private fun getPhraseText(activity: PronunciationDetailsActivity): String {
        return activity.intent.getStringExtra(PronunciationDetailsActivity.PHRASE_TEXT_EXTRA) ?: ""
    }

    private fun getPhraseId(activity: PronunciationDetailsActivity): Int {
        return activity.intent.getIntExtra(PronunciationDetailsActivity.PHRASE_ID_EXTRA, -1)
    }

    private fun getPhraseTranscription(activity: PronunciationDetailsActivity): String {
        return activity.intent.getStringExtra(PronunciationDetailsActivity.TRANSCRIPTION_EXTRA) ?: ""
    }

    private fun getPronunciationResults(activity: PronunciationDetailsActivity): List<Float> {
        return activity.intent.getFloatArrayExtra(PronunciationDetailsActivity.PRONUNCIATION_RESULTS_EXTRA)
            ?.toList()
            ?: emptyList()
    }

    private fun getSensitivity(activity: PronunciationDetailsActivity): Int {
        return activity.intent.getIntExtra(PronunciationDetailsActivity.SENSITIVITY_EXTRA, -1)
    }

    private fun getTranscriptionElements(activity: PronunciationDetailsActivity): List<TranscriptionElement> {
        return activity.intent.getParcelableArrayListExtra(
            PronunciationDetailsActivity.TRANSCRIPTION_ELEMENTS_EXTRA
        ) ?: emptyList()
    }
}
