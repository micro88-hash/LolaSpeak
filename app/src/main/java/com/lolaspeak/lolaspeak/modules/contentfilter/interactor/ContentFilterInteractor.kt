package com.lolaspeak.lolaspeak.modules.contentfilter.interactor

import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.contentfilter.presenter.ContentFilterPresenterInput
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput

class ContentFilterInteractor(
    private val presenter: ContentFilterPresenterInput,
    private val mixpanelAnalytics: MixpanelAnalyticsInput,
    private val contentFilterRequest: ContentFilterRequest?
) : ContentFilterInteractorInput {

    override fun initialize() {
        val request = contentFilterRequest
        if (request != null) {
            val items = when (request.kind) {
                ContentFilterKind.LEVEL -> getLevelItems()
                ContentFilterKind.CATEGORY -> getCategoryItems()
            }
            presenter.presentContentFilterItems(items)
        } else {
            close()
        }
    }

    private fun getCategoryItems(): List<ContentFilter> {
        val categories = contentFilterRequest?.categories
        if (categories != null) {
            return categories.map { category ->
                ContentFilter(
                    kind = ContentFilterKind.CATEGORY,
                    id = category.id,
                    categoryId = category.categoryId,
                    titleText = category.title,
                    imageUrl = category.image
                )
            }
        }
        return emptyList()
    }

    private fun getLevelItems(): List<ContentFilter> {
        return EnglishLevel.entries.map { level ->
            ContentFilter(
                kind = ContentFilterKind.LEVEL,
                id = level.name,
                titleResId = level.titleResource,
                imageResId = level.imageResource
            )
        }
    }

    override fun contentFilterSelected(contentFilter: ContentFilter) {
        presenter.closeWithResult(contentFilter)
    }

    override fun close() {
        presenter.close()
    }
}
