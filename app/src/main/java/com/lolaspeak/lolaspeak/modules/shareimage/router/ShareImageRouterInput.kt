package com.lolaspeak.lolaspeak.modules.shareimage.router

import android.net.Uri

interface ShareImageRouterInput {

    fun close(): Unit
    fun openShareImage(imageUri: Uri): Unit
}
