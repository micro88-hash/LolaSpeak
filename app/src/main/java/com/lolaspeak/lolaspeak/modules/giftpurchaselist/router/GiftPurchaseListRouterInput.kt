package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router

import android.net.Uri

interface GiftPurchaseListRouterInput {

    fun close(): Unit
    fun openFutureContentHint(): Unit
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit
}
