package com.lolaspeak.lolaspeak.modules.giftpurchase.router;

import android.net.Uri;
import kotlin.Metadata;

/* compiled from: GiftPurchaseRouterInput.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/router/GiftPurchaseRouterInput;", "", "close", "", "openActivationCodeShare", "imageUri", "Landroid/net/Uri;", "textToShare", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface GiftPurchaseRouterInput {
    void close();

    void openActivationCodeShare(Uri imageUri, String textToShare);
}
