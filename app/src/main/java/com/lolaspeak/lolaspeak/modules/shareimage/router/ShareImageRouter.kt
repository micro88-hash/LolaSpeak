package com.lolaspeak.lolaspeak.modules.shareimage.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity
import java.lang.ref.WeakReference

class ShareImageRouter(
    private val activity: WeakReference<ShareImageActivity>
) : ShareImageRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openShareImage(imageUri: Uri) {
        val shareImageActivity = activity.get()
        if (shareImageActivity != null) {
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_STREAM, imageUri)
            intent.clipData = ClipData.newRawUri("", imageUri)
            intent.type = "image/*"
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            shareImageActivity.startActivity(
                Intent.createChooser(intent, shareImageActivity.getString(R.string.app_name))
            )
        }
    }
}
