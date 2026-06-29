package com.lolaspeak.lolaspeak.extensions;

import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebViewExt.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"loadHtml", "", "Landroid/webkit/WebView;", "html", "", "onPageLoaded", "Lkotlin/Function0;", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WebViewExtKt {
    public static /* synthetic */ void loadHtml$default(WebView webView, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        loadHtml(webView, str, function0);
    }

    public static final void loadHtml(WebView webView, String html, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(webView, "<this>");
        Intrinsics.checkNotNullParameter(html, "html");
        webView.setBackgroundColor(0);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewExtKt$loadHtml$1(webView));
        webView.addJavascriptInterface(new WebViewExtKt$loadHtml$2(webView, function0), "Android");
        webView.loadDataWithBaseURL("about:blank", html, "text/html", "utf-8", null);
    }
}
