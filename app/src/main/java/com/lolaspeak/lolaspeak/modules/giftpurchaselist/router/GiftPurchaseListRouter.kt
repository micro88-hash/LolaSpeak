package com.lolaspeak.lolaspeak.modules.giftpurchaselist.router;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseListRouter.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/router/GiftPurchaseListRouter;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/router/GiftPurchaseListRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/activity/GiftPurchaseListActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openFutureContentHint", "openActivationCodeShare", "imageUri", "Landroid/net/Uri;", "textToShare", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseListRouter implements GiftPurchaseListRouterInput {
    private final WeakReference<GiftPurchaseListActivity> activity;

    public GiftPurchaseListRouter(WeakReference<GiftPurchaseListActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput
    public void close() {
        GiftPurchaseListActivity giftPurchaseListActivity = this.activity.get();
        if (giftPurchaseListActivity != null) {
            giftPurchaseListActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput
    public void openFutureContentHint() {
        GiftPurchaseListActivity giftPurchaseListActivity = this.activity.get();
        if (giftPurchaseListActivity != null) {
            LockedContentHint.Companion.newInstance$default(LockedContentHint.INSTANCE, R.drawable.ic_locked_content_glassy, R.string.screen_journey_locked_content_hint_text, 0, 4, null).show(giftPurchaseListActivity.getSupportFragmentManager(), LockedContentHint.TAG);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput
    public void openActivationCodeShare(Uri imageUri, String textToShare) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(textToShare, "textToShare");
        GiftPurchaseListActivity giftPurchaseListActivity = this.activity.get();
        if (giftPurchaseListActivity != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", imageUri);
            intent.putExtra("android.intent.extra.TEXT", textToShare);
            intent.setClipData(ClipData.newRawUri("", imageUri));
            intent.setType("text/plain");
            intent.addFlags(1);
            giftPurchaseListActivity.startActivity(Intent.createChooser(intent, giftPurchaseListActivity.getString(R.string.app_name)));
        }
    }
}
