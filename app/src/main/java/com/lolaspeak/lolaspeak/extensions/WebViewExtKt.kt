package com.lolaspeak.lolaspeak.extensions

import android.webkit.WebView
import kotlin.Unit
import kotlin.jvm.functions.Function0
fun loadHtml(webView: WebView, html: String, function0: Function0<Unit>) {
    webView.setBackgroundColor(0)
    webView.getSettings().setJavaScriptEnabled(true)
    webView.setWebViewClient(WebViewExtKt$loadHtml$1(webView))
    webView.addJavascriptInterface(WebViewExtKt$loadHtml$2(webView, function0), "Android")
    webView.loadDataWithBaseURL("about:blank", html, "text/html", "utf-8", null)
}
