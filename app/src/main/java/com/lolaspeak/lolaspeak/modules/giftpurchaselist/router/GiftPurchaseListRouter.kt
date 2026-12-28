package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity
import java.lang.ref.WeakReference

class GiftPurchaseListRouter(
    private val activity: WeakReference<GiftPurchaseListActivity>
) : GiftPurchaseListRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openFutureContentHint() {
        val giftPurchaseListActivity = activity.get()
        if (giftPurchaseListActivity != null) {
            LockedContentHint.INSTANCE.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text
            ).show(giftPurchaseListActivity.supportFragmentManager, LockedContentHint.TAG)
        }
    }

    override fun openActivationCodeShare(imageUri: Uri, textToShare: String) {
        val giftPurchaseListActivity = activity.get()
        if (giftPurchaseListActivity != null) {
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_STREAM, imageUri)
            intent.putExtra(Intent.EXTRA_TEXT, textToShare)
            intent.clipData = ClipData.newRawUri("", imageUri)
            intent.type = "text/plain"
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            giftPurchaseListActivity.startActivity(
                Intent.createChooser(intent, giftPurchaseListActivity.getString(R.string.app_name))
            )
        }
    }
}
