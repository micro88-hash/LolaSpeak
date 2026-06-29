package com.lolaspeak.lolaspeak.modules.shareimage.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import java.lang.ref.WeakReference
class ShareImageRouter : ShareImageRouterInput {
    private var xi: ,
    fun ShareImageRouter(activity: WeakReference<ShareImageActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val shareImageActivity: ShareImageActivity = activity.get()
        if (shareImageActivity != null) {
        shareImageActivity.finish()
    }
    fun openShareImage(imageUri: Uri): Unit {
        val shareImageActivity: ShareImageActivity = activity.get()
        if (shareImageActivity != null) {
        val intent: Intent = Intent("android.intent.action.SEND")
        intent.putExtra("android.intent.extra.STREAM", imageUri)
        intent.setClipData(ClipData.newRawUri("", imageUri))
        intent.setType("image/*")
        intent.addFlags(1)
        shareImageActivity.startActivity(Intent.createChooser(intent, shareImageActivity.getString(R.string.app_name)))
    }
}
