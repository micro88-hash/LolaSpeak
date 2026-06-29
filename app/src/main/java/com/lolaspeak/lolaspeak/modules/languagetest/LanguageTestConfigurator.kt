package com.lolaspeak.lolaspeak.modules.languagetest

import android.app.Application
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractor
import com.lolaspeak.lolaspeak.modules.languagetest.networking.LanguageTestNetworking
import com.lolaspeak.lolaspeak.modules.languagetest.presenter.LanguageTestPresenter
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouter
import com.lolaspeak.lolaspeak.modules.wordstolearn.networking.WordsToLearnNetworking
import com.lolaspeak.lolaspeak.networking.NetworkApi
import java.lang.ref.WeakReference
object LanguageTestConfigurator {
    private var xi: ,
    private var languageTestRouter: LanguageTestRouter
    private var languageTestPresenter: LanguageTestPresenter
    private var application: Application
    private var application2: Application
    fun getStartPracticeAfter(activity: LanguageTestActivity): Boolean {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)
    }
    fun getShowExtendedTest(activity: LanguageTestActivity): Boolean {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.SHOW_EXTENDED_TEST_EXTRA, false)
    }
    fun getShowPrepareScreen(activity: LanguageTestActivity): Boolean {
        return activity.getIntent().getBooleanExtra(LanguageTestActivity.SHOW_PREPARE_SCREEN_EXTRA, false)
    }
}
