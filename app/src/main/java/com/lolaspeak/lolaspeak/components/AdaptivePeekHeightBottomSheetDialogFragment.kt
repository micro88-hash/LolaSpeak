package com.lolaspeak.lolaspeak.components;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.fragment.app.FragmentActivity;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdaptivePeekHeightBottomSheetDialogFragment.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0005H\u0004R\u001a\u0010\u0004\u001a\u00020\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/AdaptivePeekHeightBottomSheetDialogFragment;", "Lcom/lolaspeak/lolaspeak/components/EdgeToEdgeBottomSheetDialogFragment;", "<init>", "()V", "availableScreenHeight", "", "getAvailableScreenHeight", "()I", "setAvailableScreenHeight", "(I)V", "normalViewHeight", "getNormalViewHeight", "setNormalViewHeight", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "initializeHeightParams", "rootView", "adjustPeekHeight", "peekHeight", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class AdaptivePeekHeightBottomSheetDialogFragment extends EdgeToEdgeBottomSheetDialogFragment {
    private int availableScreenHeight;
    private int normalViewHeight;

    protected final int getAvailableScreenHeight() {
        return this.availableScreenHeight;
    }

    protected final void setAvailableScreenHeight(int i) {
        this.availableScreenHeight = i;
    }

    protected final int getNormalViewHeight() {
        return this.normalViewHeight;
    }

    protected final void setNormalViewHeight(int i) {
        this.normalViewHeight = i;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeHeightParams(view);
    }

    private final void initializeHeightParams(final View rootView) {
        Insets systemInsets;
        Size fullScreenSize;
        FragmentActivity activity = getActivity();
        int i = 0;
        int height = (activity == null || (fullScreenSize = ContextExtKt.getFullScreenSize(activity)) == null) ? 0 : fullScreenSize.getHeight();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (systemInsets = ContextExtKt.getSystemInsets(activity2)) != null) {
            i = systemInsets.top;
        }
        this.availableScreenHeight = height - i;
        if (rootView.isLaidOut() && !rootView.isLayoutRequested()) {
            setNormalViewHeight(rootView.getHeight());
            adjustPeekHeight(getNormalViewHeight());
        } else {
            rootView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.components.AdaptivePeekHeightBottomSheetDialogFragment$initializeHeightParams$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    AdaptivePeekHeightBottomSheetDialogFragment.this.setNormalViewHeight(rootView.getHeight());
                    AdaptivePeekHeightBottomSheetDialogFragment adaptivePeekHeightBottomSheetDialogFragment = AdaptivePeekHeightBottomSheetDialogFragment.this;
                    adaptivePeekHeightBottomSheetDialogFragment.adjustPeekHeight(adaptivePeekHeightBottomSheetDialogFragment.getNormalViewHeight());
                }
            });
        }
    }

    protected final void adjustPeekHeight(int peekHeight) {
        View findViewById;
        Dialog dialog = getDialog();
        if (dialog == null || (findViewById = dialog.findViewById(R.id.design_bottom_sheet)) == null || peekHeight <= 0) {
            return;
        }
        BottomSheetBehavior from = BottomSheetBehavior.from(findViewById);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        from.setPeekHeight(peekHeight);
    }
}
