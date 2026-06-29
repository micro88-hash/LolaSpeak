package com.lolaspeak.lolaspeak.modules.shareimage.router;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareImageRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shareimage/router/ShareImageRouter;", "Lcom/lolaspeak/lolaspeak/modules/shareimage/router/ShareImageRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/shareimage/activity/ShareImageActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openShareImage", "imageUri", "Landroid/net/Uri;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShareImageRouter implements ShareImageRouterInput {
    private final WeakReference<ShareImageActivity> activity;

    public ShareImageRouter(WeakReference<ShareImageActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouterInput
    public void close() {
        ShareImageActivity shareImageActivity = this.activity.get();
        if (shareImageActivity != null) {
            shareImageActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouterInput
    public void openShareImage(Uri imageUri) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        ShareImageActivity shareImageActivity = this.activity.get();
        if (shareImageActivity != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", imageUri);
            intent.setClipData(ClipData.newRawUri("", imageUri));
            intent.setType("image/*");
            intent.addFlags(1);
            shareImageActivity.startActivity(Intent.createChooser(intent, shareImageActivity.getString(R.string.app_name)));
        }
    }
}
