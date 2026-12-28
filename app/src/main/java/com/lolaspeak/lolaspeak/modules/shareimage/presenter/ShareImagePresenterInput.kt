package com.lolaspeak.lolaspeak.modules.shareimage.presenter

import android.net.Uri

interface ShareImagePresenterInput {

    fun close(): Unit
    fun presentShareImage(imageUri: Uri): Unit
    fun presentImage(imageUri: Uri): Unit
}
