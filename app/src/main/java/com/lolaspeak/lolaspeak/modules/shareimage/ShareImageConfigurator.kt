package com.lolaspeak.lolaspeak.modules.shareimage;

import com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity;
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractor;
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenter;
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouter;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareImageConfigurator.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shareimage/ShareImageConfigurator;", "", "<init>", "()V", "configure", "", "activity", "Lcom/lolaspeak/lolaspeak/modules/shareimage/activity/ShareImageActivity;", "getImageUrl", "", "getStreakCount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShareImageConfigurator {
    public static final ShareImageConfigurator INSTANCE = new ShareImageConfigurator();

    private ShareImageConfigurator() {
    }

    public final void configure(ShareImageActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.configure(new ShareImageInteractor(new ShareImagePresenter(new WeakReference(activity)), getImageUrl(activity), getStreakCount(activity)), new ShareImageRouter(new WeakReference(activity)));
    }

    private final String getImageUrl(ShareImageActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(ShareImageActivity.IMAGE_URL_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }

    private final String getStreakCount(ShareImageActivity activity) {
        String stringExtra = activity.getIntent().getStringExtra(ShareImageActivity.STREAK_COUNT_EXTRA);
        return stringExtra == null ? "" : stringExtra;
    }
}
