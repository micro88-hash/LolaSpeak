package com.lolaspeak.lolaspeak.extensions

import android.app.Activity
import android.view.View
import com.lolaspeak.lolaspeak.R
import java.io.File
import kotlin.collections.ArraysKt
import kotlin.text.StringsKt
fun getOutputDirectory(activity: Activity) {
    File file
    val externalMediaDirs: Array<File> = activity.getExternalMediaDirs()
    Intrinsics.checkNotNullExpressionValue(externalMediaDirs, "getExternalMediaDirs(...)")
    val file2: File = (File) firstOrNull(externalMediaDirs)
    if (file2 != null) {
    val string: String = activity.getResources().getString(R.string.app_name)
    Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
    file = File(file2, replace$default(string, " ", "", false, 4, (Object) null))
    file.mkdirs()
    } else {
    file = null
    if (file != null && file.exists()) {
    return file
    val filesDir: File = activity.getFilesDir()
    Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)")
    return filesDir
}

fun getViewHeightById(activity: Activity, i: Int) {
    val findViewById: View = activity.findViewById(i)
    if (findViewById != null) {
    return findViewById.getHeight()
    return 0
}
