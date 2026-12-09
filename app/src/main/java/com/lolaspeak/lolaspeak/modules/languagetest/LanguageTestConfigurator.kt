package com.lolaspeak.lolaspeak.modules.languagetest

import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenter
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouter
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference

object LanguageTestConfigurator {

    fun configure(activity: LanguageTestActivity) {
        val languageTestRouter = LanguageTestRouter(WeakReference(activity))
        val languageTestPresenter = LanguageTestPresenter(WeakReference(activity))
        val application = activity.application as Application
        activity.configure(
            LanguageTestInteractor(
                languageTestPresenter,
                LanguageTestNetworking(NetworkApi.INSTANCE.service),
                WordsToLearnNetworking(NetworkApi.INSTANCE.service),
                application.localStorage,
                application.mixpanelAnalytics,
                getStartPracticeAfter(activity),
                getShowExtendedTest(activity),
                getShowPrepareScreen(activity),
            ),
            languageTestRouter,
        )
    }

    private fun getStartPracticeAfter(activity: LanguageTestActivity): Boolean =
        activity.intent.getBooleanExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)

    private fun getShowExtendedTest(activity: LanguageTestActivity): Boolean =
        activity.intent.getBooleanExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, false)

    private fun getShowPrepareScreen(activity: LanguageTestActivity): Boolean =
        activity.intent.getBooleanExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, false)
}
