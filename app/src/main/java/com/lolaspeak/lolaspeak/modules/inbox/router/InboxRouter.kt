package com.lolaspeak.lolaspeak.modules.inbox.router;

import android.content.Intent;
import com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InboxRouter.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/inbox/router/InboxRouter;", "Lcom/lolaspeak/lolaspeak/modules/inbox/router/InboxRouterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/inbox/activity/InboxActivity;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "openTipsActivity", "tipId", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InboxRouter implements InboxRouterInput {
    private final WeakReference<InboxActivity> activity;

    public InboxRouter(WeakReference<InboxActivity> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouterInput
    public void close() {
        InboxActivity inboxActivity = this.activity.get();
        if (inboxActivity != null) {
            inboxActivity.finish();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouterInput
    public void openTipsActivity(int tipId) {
        Intent intent = new Intent(this.activity.get(), (Class<?>) TipsActivity.class);
        intent.putExtra("TIP_ID_EXTRA", tipId);
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.INBOX);
        intent.putExtra(TipsActivity.TIPS_SOURCE_EXTRA, TipsSource.INBOX_VIDEO);
        InboxActivity inboxActivity = this.activity.get();
        if (inboxActivity != null) {
            inboxActivity.startActivity(intent);
        }
    }
}
