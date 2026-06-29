package com.lolaspeak.lolaspeak.modules.grammardetails

import android.app.Application
import com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity
import com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractor
import com.lolaspeak.lolaspeak.modules.grammardetails.presenter.GrammarDetailsPresenter
import com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouter
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.lolaspeak.lolaspeak.services.grammardetails.GrammarDetailsService
import java.io.Serializable
import java.lang.ref.WeakReference
import java.util.ArrayList
import java.util.List
import kotlin.collections.CollectionsKt
object GrammarDetailsConfigurator {
    private var xi: ,
    private var grammarDetailsRouter: GrammarDetailsRouter
    private var grammarDetailsPresenter: GrammarDetailsPresenter
    private var application: Application
    private var application2: Application
    fun getOriginalText(activity: GrammarDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getOriginalTextEnglish(activity: GrammarDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(GrammarDetailsActivity.ORIGINAL_TEXT_ENGLISH_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getRecognizedText(activity: GrammarDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(GrammarDetailsActivity.RECOGNIZED_TEXT_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getTargetText(activity: GrammarDetailsActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(GrammarDetailsActivity.TARGET_TEXT_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getIncorrectMeaning(activity: GrammarDetailsActivity): Boolean {
        return activity.getIntent().getBooleanExtra(GrammarDetailsActivity.INCORRECT_MEANING_EXTRA, false)
    }
    fun getMistakeIndices(activity: GrammarDetailsActivity): List<WordIndex> {
        val parcelableArrayListExtra: ArrayList = activity.getIntent().getParcelableArrayListExtra(GrammarDetailsActivity.MISTAKE_INDICES_EXTRA)
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : emptyList()
    }
    fun getImprovedIndices(activity: GrammarDetailsActivity): List<WordIndex> {
        val parcelableArrayListExtra: ArrayList = activity.getIntent().getParcelableArrayListExtra(GrammarDetailsActivity.IMPROVED_INDICES_EXTRA)
        return parcelableArrayListExtra != null ? parcelableArrayListExtra : emptyList()
    }
    fun getGrammarTask(activity: GrammarDetailsActivity): String {
        return activity.getIntent().getStringExtra(GrammarDetailsActivity.GRAMMAR_TASK)
    }
    fun getAssignmentText(activity: GrammarDetailsActivity): String {
        return activity.getIntent().getStringExtra(GrammarDetailsActivity.ASSIGNMENT_TEXT)
    }
    fun getSource(activity: GrammarDetailsActivity): Source {
        val serializableExtra: Serializable = activity.getIntent().getSerializableExtra("ACTIVITY_SOURCE_EXTRA")
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source")
        return (Source) serializableExtra
    }
}
