package com.lolaspeak.lolaspeak.modules.shareimage.activity

import android.net.Uri

interface ShareImageActivityInput {

    fun close(): Unit
    fun displayShareImage(imageUri: Uri): Unit
    fun displayImage(imageUri: Uri): Unit
}
