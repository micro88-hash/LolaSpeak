package com.lolaspeak.lolaspeak.modules.shareimage

import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractor
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenter
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouter
import java.lang.ref.WeakReference

object ShareImageConfigurator {

    fun configure(activity: ShareImageActivity) {
        val router = ShareImageRouter(WeakReference(activity))
        val presenter = ShareImagePresenter(WeakReference(activity))
        val interactor = ShareImageInteractor(
            presenter,
            getImageUrl(activity),
            getStreakCount(activity)
        )
        activity.configure(interactor, router)
    }

    private fun getImageUrl(activity: ShareImageActivity): String {
        return activity.intent.getStringExtra(ShareImageActivity.IMAGE_URL_EXTRA) ?: ""
    }

    private fun getStreakCount(activity: ShareImageActivity): String {
        return activity.intent.getStringExtra(ShareImageActivity.STREAK_COUNT_EXTRA) ?: ""
    }
}
