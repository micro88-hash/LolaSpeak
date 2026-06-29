package com.lolaspeak.lolaspeak.components;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: KeyboardAwareBottomSheetDialogFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0004¨\u0006\f"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/KeyboardAwareBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/components/AdaptivePeekHeightBottomSheetDialogFragment;", "<init>", "()V", "handleKeyboardHeightChange", "", "rootView", "Landroid/view/View;", "imeOverlayBottom", "", "imeHeight", "navBarHeight", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class KeyboardAwareBottomSheetDialogFragment extends AdaptivePeekHeightBottomSheetDialogFragment {
    protected final void handleKeyboardHeightChange(View rootView, int imeOverlayBottom, int imeHeight, int navBarHeight) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        int paddingBottom = rootView.getPaddingBottom();
        if (imeHeight > 0 && paddingBottom == 0) {
            adjustPeekHeight(getAvailableScreenHeight());
            int i = (imeHeight - imeOverlayBottom) - navBarHeight;
            int availableScreenHeight = ((getAvailableScreenHeight() - rootView.getHeight()) - i) - navBarHeight;
            if (availableScreenHeight < 0) {
                try {
                    ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
                    if (layoutParams2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams.topMargin = availableScreenHeight;
                        rootView.setLayoutParams(marginLayoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                } catch (Exception unused) {
                }
            }
            rootView.setPadding(0, 0, 0, i);
        }
        if (imeHeight == 0) {
            rootView.setPadding(0, 0, 0, 0);
            try {
                layoutParams = rootView.getLayoutParams();
            } catch (Exception unused2) {
            }
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams2.topMargin = 0;
                rootView.setLayoutParams(marginLayoutParams2);
                adjustPeekHeight(getNormalViewHeight());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
