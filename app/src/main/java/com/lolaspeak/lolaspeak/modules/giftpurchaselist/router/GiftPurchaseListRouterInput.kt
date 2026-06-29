package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router

import android.net.Uri
interface GiftPurchaseListRouterInput {

    fun close(): Unit
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit
    fun openFutureContentHint(): Unit
}
