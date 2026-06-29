package com.lolaspeak.lolaspeak.helpers;

import android.content.Context;
import android.view.View;
import com.facebook.appevents.AppEventsConstants;
import com.revenuecat.purchases.common.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIHelper.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0007J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005H\u0007J2\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/UIHelper;", "", "<init>", "()V", "dip2px", "", "context", "Landroid/content/Context;", "dpValue", "", "px2dip", "pxValue", "getRelativeTop", "theView", "Landroid/view/View;", "topView", "formatSecondsTo_mm_ss", "", "durationInSeconds", "calculateSizeToFit", "Lkotlin/Pair;", "originalWidth", "originalHeight", "maxWidth", "maxHeight", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UIHelper {
    public static final UIHelper INSTANCE = new UIHelper();

    private UIHelper() {
    }

    @JvmStatic
    public static final int dip2px(Context context, float dpValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((dpValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    public static final int px2dip(Context context, float pxValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((pxValue / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JvmStatic
    public static final int getRelativeTop(View theView, View topView) {
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(topView, "topView");
        if (Intrinsics.areEqual(theView.getParent(), topView)) {
            return theView.getTop();
        }
        int top = theView.getTop();
        Object parent = theView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        return top + getRelativeTop((View) parent, topView);
    }

    @JvmStatic
    public static final String formatSecondsTo_mm_ss(int durationInSeconds) {
        int i = durationInSeconds / 60;
        int i2 = durationInSeconds % 60;
        return i + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (i2 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + i2 : String.valueOf(i2));
    }

    public final Pair<Integer, Integer> calculateSizeToFit(int originalWidth, int originalHeight, int maxWidth, int maxHeight) {
        float f = originalWidth / originalHeight;
        if (originalWidth > maxWidth) {
            originalHeight = (int) (maxWidth / f);
            originalWidth = maxWidth;
        }
        if (originalHeight > maxHeight) {
            originalWidth = (int) (maxHeight * f);
        } else {
            maxHeight = originalHeight;
        }
        return new Pair<>(Integer.valueOf(originalWidth), Integer.valueOf(maxHeight));
    }
}
