package com.lolaspeak.lolaspeak.modules.giftpurchase.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity
import java.lang.ref.WeakReference
class GiftPurchaseRouter : GiftPurchaseRouterInput {
    private var xi: ,
    fun GiftPurchaseRouter(activity: WeakReference<GiftPurchaseActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftPurchaseActivity: GiftPurchaseActivity = activity.get()
        if (giftPurchaseActivity != null) {
        giftPurchaseActivity.finish()
    }
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit {
        val giftPurchaseActivity: GiftPurchaseActivity = activity.get()
        if (giftPurchaseActivity != null) {
        val intent: Intent = Intent("android.intent.action.SEND")
        intent.putExtra("android.intent.extra.STREAM", imageUri)
        intent.putExtra("android.intent.extra.TEXT", textToShare)
        intent.setClipData(ClipData.newRawUri("", imageUri))
        intent.setType("text/plain")
        intent.addFlags(1)
        giftPurchaseActivity.startActivity(Intent.createChooser(intent, giftPurchaseActivity.getString(R.string.app_name)))
    }
}
