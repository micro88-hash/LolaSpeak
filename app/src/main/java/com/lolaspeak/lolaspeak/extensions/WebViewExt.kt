package com.lolaspeak.lolaspeak.extensions

import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient

private const val PAGE_LOADED_JS = """
(function() {
    function notifyLoaded() {
        Android.onPageFullyLoaded();
    }

    if (document.readyState === 'complete') {
        setTimeout(notifyLoaded, 0);
    } else {
        window.addEventListener('load', function() {
            setTimeout(notifyLoaded, 0);
        });
    }
})();
"""

@JvmOverloads
fun WebView.loadHtml(html: String, onPageLoaded: (() -> Unit)? = null) {
    setBackgroundColor(0)
    settings.javaScriptEnabled = true
    webViewClient = object : WebViewClient() {
        override fun onPageFinished(view: WebView?, url: String?) {
            super.onPageFinished(view, url)
            this@loadHtml.evaluateJavascript(PAGE_LOADED_JS, null)
        }
    }
    addJavascriptInterface(PageLoadedJsInterface(this, onPageLoaded), "Android")
    loadDataWithBaseURL("about:blank", html, "text/html", "utf-8", null)
}

private class PageLoadedJsInterface(
    private val webView: WebView,
    private val onPageLoaded: (() -> Unit)?,
) {
    @JavascriptInterface
    fun onPageFullyLoaded() {
        webView.postDelayed({
            onPageLoaded?.invoke()
        }, 100L)
    }
}
