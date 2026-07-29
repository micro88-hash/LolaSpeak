package com.lolaspeak.lolaspeak.extensions

import android.app.Activity
import android.view.View
import androidx.annotation.IdRes
import com.lolaspeak.lolaspeak.R
import java.io.File

fun Activity.getOutputDirectory(): File? {
    var file: File? = null
    val mediaDir: File? = this.externalMediaDirs.firstOrNull()
    if (mediaDir != null) {
        val string: String = this.resources.getString(R.string.app_name)
        file = File(mediaDir, string.replace(" ", "", false))
        file.mkdirs()
    }
    if (file != null && file.exists()) {
        return file
    }
    return this.filesDir
}

fun Activity.getViewHeightById(@IdRes viewId: Int): Int {
    return findViewById<View>(viewId)?.height ?: 0
}
