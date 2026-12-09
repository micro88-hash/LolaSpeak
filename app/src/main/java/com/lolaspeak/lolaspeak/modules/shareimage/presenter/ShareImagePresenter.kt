package com.lolaspeak.lolaspeak.modules.shareimage.presenter

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivityInput
import java.lang.ref.WeakReference

class ShareImagePresenter(
    private val activity: WeakReference<ShareImageActivityInput>
) : ShareImagePresenterInput {

    override fun close() {
        activity.get()?.close()
    }

    override fun presentShareImage(imageUri: Uri) {
        activity.get()?.displayShareImage(imageUri)
    }

    override fun presentImage(imageUri: Uri) {
        activity.get()?.displayImage(imageUri)
    }
}
