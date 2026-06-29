package com.lolaspeak.lolaspeak.modules.journeysettings.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import java.lang.ref.WeakReference
class JourneySettingsRouter : JourneySettingsRouterInput {
    private var xi: ,
    fun JourneySettingsRouter(activity: WeakReference<JourneySettingsActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val journeySettingsActivity: JourneySettingsActivity = activity.get()
        if (journeySettingsActivity != null) {
        journeySettingsActivity.finish()
    }
    fun openFutureContentHint(): Unit {
        val journeySettingsActivity: JourneySettingsActivity = activity.get()
        if (journeySettingsActivity != null) {
        LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(journeySettingsActivity.getSupportFragmentManager(), LockedContentHint.TAG)
    }
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit {
        val journeySettingsActivity: JourneySettingsActivity = activity.get()
        if (journeySettingsActivity != null) {
        val intent: Intent = Intent("android.intent.action.SEND")
        intent.putExtra("android.intent.extra.STREAM", imageUri)
        intent.putExtra("android.intent.extra.TEXT", textToShare)
        intent.setClipData(ClipData.newRawUri("", imageUri))
        intent.setType("text/plain")
        intent.addFlags(1)
        journeySettingsActivity.startActivity(Intent.createChooser(intent, journeySettingsActivity.getString(R.string.app_name)))
    }
}
