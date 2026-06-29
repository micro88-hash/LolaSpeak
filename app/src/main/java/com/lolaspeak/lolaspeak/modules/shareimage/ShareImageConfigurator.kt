package com.lolaspeak.lolaspeak.modules.shareimage

import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractor
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenter
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouter
import java.lang.ref.WeakReference
object ShareImageConfigurator {
    private var xi: ,
    fun getImageUrl(activity: ShareImageActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(ShareImageActivity.IMAGE_URL_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
    fun getStreakCount(activity: ShareImageActivity): String {
        val stringExtra: String = activity.getIntent().getStringExtra(ShareImageActivity.STREAK_COUNT_EXTRA)
        val stringExtra: return == null ? "" : stringExtra
    }
}
