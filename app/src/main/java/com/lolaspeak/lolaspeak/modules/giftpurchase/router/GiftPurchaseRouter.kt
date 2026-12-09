package com.lolaspeak.lolaspeak.modules.giftpurchase.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import java.lang.ref.WeakReference

class GiftPurchaseRouter(
    private val activity: WeakReference<GiftPurchaseActivity>
) : GiftPurchaseRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openActivationCodeShare(imageUri: Uri, textToShare: String) {
        val giftPurchaseActivity = activity.get()
        if (giftPurchaseActivity != null) {
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_STREAM, imageUri)
            intent.putExtra(Intent.EXTRA_TEXT, textToShare)
            intent.clipData = ClipData.newRawUri("", imageUri)
            intent.type = "text/plain"
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            giftPurchaseActivity.startActivity(
                Intent.createChooser(intent, giftPurchaseActivity.getString(R.string.app_name))
            )
        }
    }
}
