package com.lolaspeak.lolaspeak.modules.contentfilter.activity;

import android.content.Context;
import android.content.Intent;
import androidx.activity.result.contract.ActivityResultContract;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterResultContract.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0002H\u0016J\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/activity/ContentFilterResultContract;", "Landroidx/activity/result/contract/ActivityResultContract;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilterRequest;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "input", "parseResult", "resultCode", "", "intent", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterResultContract extends ActivityResultContract<ContentFilterRequest, ContentFilter> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    public Intent createIntent(Context context, ContentFilterRequest input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intent = new Intent(context, (Class<?>) ContentFilterActivity.class);
        intent.putExtra(ContentFilterActivity.CONTENT_FILTER_REQUEST_EXTRA, input);
        return intent;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.activity.result.contract.ActivityResultContract
    public ContentFilter parseResult(int resultCode, Intent intent) {
        if (resultCode != -1 || intent == null) {
            return null;
        }
        return (ContentFilter) intent.getParcelableExtra(ContentFilterActivity.CONTENT_FILTER_RESULT_EXTRA);
    }
}
