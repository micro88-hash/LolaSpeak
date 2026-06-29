package com.lolaspeak.lolaspeak.modules.shareimage.activity

import android.net.Uri
interface ShareImageActivityInput {

    fun close(): Unit
    fun displayImage(imageUri: Uri): Unit
    fun displayShareImage(imageUri: Uri): Unit
}
