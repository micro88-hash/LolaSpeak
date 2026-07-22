package com.lolaspeak.lolaspeak.modules.journeysettings.router

import android.content.ClipData
import android.content.Intent
import android.net.Uri
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LockedContentHint
import com.lolaspeak.lolaspeak.modules.journeysettings.activity.JourneySettingsActivity
import java.lang.ref.WeakReference

class JourneySettingsRouter(
    private val activity: WeakReference<JourneySettingsActivity>
) : JourneySettingsRouterInput {

    override fun close() {
        activity.get()?.finish()
    }

    override fun openFutureContentHint() {
        activity.get()?.let { activity ->
            LockedContentHint.newInstance(
                R.drawable.ic_locked_content_glassy,
                R.string.screen_journey_locked_content_hint_text
            ).show(activity.supportFragmentManager, LockedContentHint.TAG)
        }
    }

    override fun openActivationCodeShare(imageUri: Uri, textToShare: String) {
        activity.get()?.let { activity ->
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_STREAM, imageUri)
            intent.putExtra(Intent.EXTRA_TEXT, textToShare)
            intent.clipData = ClipData.newRawUri("", imageUri)
            intent.type = "text/plain"
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            activity.startActivity(
                Intent.createChooser(intent, activity.getString(R.string.app_name))
            )
        }
    }
}
