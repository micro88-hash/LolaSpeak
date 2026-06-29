package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity
import java.lang.ref.WeakReference
class GiftPurchaseListRouter : GiftPurchaseListRouterInput {
    private var xi: ,
    fun GiftPurchaseListRouter(activity: WeakReference<GiftPurchaseListActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val giftPurchaseListActivity: GiftPurchaseListActivity = activity.get()
        if (giftPurchaseListActivity != null) {
        giftPurchaseListActivity.finish()
    }
    fun openFutureContentHint(): Unit {
        val giftPurchaseListActivity: GiftPurchaseListActivity = activity.get()
        if (giftPurchaseListActivity != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(giftPurchaseListActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit {
        val giftPurchaseListActivity: GiftPurchaseListActivity = activity.get()
        if (giftPurchaseListActivity != null) {
        val intent: Intent = Intent("android.intent.action.SEND")
        intent.putExtra("android.intent.extra.STREAM", imageUri)
        intent.putExtra("android.intent.extra.TEXT", textToShare)
        intent.setClipData(ClipData.newRawUri("", imageUri))
        intent.setType("text/plain")
        intent.addFlags(1)
        giftPurchaseListActivity.startActivity(Intent.createChooser(intent, giftPurchaseListActivity.getString(R.string.app_name)))
    }
}
