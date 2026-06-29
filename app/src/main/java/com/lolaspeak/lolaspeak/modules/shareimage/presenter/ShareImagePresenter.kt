package com.lolaspeak.lolaspeak.modules.shareimage.presenter

import android.net.Uri
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivityInput
import java.lang.ref.WeakReference
class ShareImagePresenter : ShareImagePresenterInput {
    private var xi: ,
    fun ShareImagePresenter(activity: WeakReference<ShareImageActivityInput>): public {
        activity = activity
    }
    fun close(): Unit {
        val shareImageActivityInput: ShareImageActivityInput = activity.get()
        if (shareImageActivityInput != null) {
        shareImageActivityInput.close()
    }
    fun presentShareImage(imageUri: Uri): Unit {
        val shareImageActivityInput: ShareImageActivityInput = activity.get()
        if (shareImageActivityInput != null) {
        shareImageActivityInput.displayShareImage(imageUri)
    }
    fun presentImage(imageUri: Uri): Unit {
        val shareImageActivityInput: ShareImageActivityInput = activity.get()
        if (shareImageActivityInput != null) {
        shareImageActivityInput.displayImage(imageUri)
    }
}
