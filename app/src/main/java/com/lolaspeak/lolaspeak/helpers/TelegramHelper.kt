package com.lolaspeak.lolaspeak.helpers

import android.content.Context
import android.content.Intent
import android.net.Uri
class TelegramHelper {
    private var xi: ,
    private var d2: ,
    private var k: ,
    fun Companion(): private {

    }
    fun displayTelegram(context: Context, src: String): Unit {
        Intent intent
        try {
        try {
        context.getPackageManager().getPackageInfo("org.telegram.messenger", 0)
        } catch (Exception unused) {
        context.getPackageManager().getPackageInfo("org.thunderdog.challegram", 0)
        intent = Intent("android.intent.action.VIEW", Uri.parse("tg://resolve?domain=" + src))
        } catch (Exception unused2) {
        intent = Intent("android.intent.action.VIEW", Uri.parse("https://www.telegram.me/" + src))
        context.startActivity(intent)
    }
}
