package com.lolaspeak.lolaspeak.modules.giftpurchase.router

import android.net.Uri

interface GiftPurchaseRouterInput {

    fun close(): Unit
    fun openActivationCodeShare(imageUri: Uri, textToShare: String): Unit
}
