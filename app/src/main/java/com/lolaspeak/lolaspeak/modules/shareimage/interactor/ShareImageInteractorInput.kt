package com.lolaspeak.lolaspeak.modules.shareimage.interactor

import android.content.Context

interface ShareImageInteractorInput {

    fun close(): Unit
    fun initialize(context: Context): Unit
    fun requestShareImage(): Unit
}
