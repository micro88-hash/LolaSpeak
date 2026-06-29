package com.lolaspeak.lolaspeak.extensions;

import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResourcesExt.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003\"\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"isRtl", "", "Landroid/content/res/Resources;", "(Landroid/content/res/Resources;)Z", "layoutDirectionSign", "", "getLayoutDirectionSign", "(Landroid/content/res/Resources;)I", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ResourcesExtKt {
    public static final boolean isRtl(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return resources.getConfiguration().getLayoutDirection() == 1;
    }

    public static final int getLayoutDirectionSign(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "<this>");
        return isRtl(resources) ? -1 : 1;
    }
}
