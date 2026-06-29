package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router;

import android.net.Uri;
import kotlin.Metadata;

/* compiled from: GiftPurchaseListRouterInput.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/router/GiftPurchaseListRouterInput;", "", "close", "", "openFutureContentHint", "openActivationCodeShare", "imageUri", "Landroid/net/Uri;", "textToShare", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftPurchaseListRouterInput {
    void close();

    void openActivationCodeShare(Uri imageUri, String textToShare);

    void openFutureContentHint();
}
