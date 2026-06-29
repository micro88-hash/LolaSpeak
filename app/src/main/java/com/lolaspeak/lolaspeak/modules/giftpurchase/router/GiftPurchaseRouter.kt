package com.lolaspeak.lolaspeak.modules.giftpurchase.router;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseRouter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/router/GiftPurchaseRouter;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/router/GiftPurchaseRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/activity/GiftPurchaseActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openActivationCodeShare", "imageUri", "Landroid/net/Uri;", "textToShare", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseRouter implements GiftPurchaseRouterInput {
    private final WeakReference<GiftPurchaseActivity> activity;

    public GiftPurchaseRouter(WeakReference<GiftPurchaseActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput
    public void close() {
        GiftPurchaseActivity giftPurchaseActivity = this.activity.get();
        if (giftPurchaseActivity != null) {
            giftPurchaseActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput
    public void openActivationCodeShare(Uri imageUri, String textToShare) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(textToShare, "textToShare");
        GiftPurchaseActivity giftPurchaseActivity = this.activity.get();
        if (giftPurchaseActivity != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", imageUri);
            intent.putExtra("android.intent.extra.TEXT", textToShare);
            intent.setClipData(ClipData.newRawUri("", imageUri));
            intent.setType("text/plain");
            intent.addFlags(1);
            giftPurchaseActivity.startActivity(Intent.createChooser(intent, giftPurchaseActivity.getString(R.string.app_name)));
        }
    }
}
