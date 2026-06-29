package com.lolaspeak.lolaspeak.modules.profile.components;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarouselScrollListener.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/components/CarouselScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "<init>", "()V", "onScrolled", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "", "dy", "updateItemTransformations", "applyInitialTransformations", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CarouselScrollListener extends RecyclerView.OnScrollListener {
    private static final float ALPHA_CENTER = 1.0f;
    private static final float ALPHA_SIDE = 0.3f;
    private static final float SCALE_CENTER = 1.0f;
    private static final float SCALE_SIDE = 0.6f;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        updateItemTransformations(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateItemTransformations(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null) == null) {
            return;
        }
        float width = recyclerView.getWidth() / 2.0f;
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            float min = Math.min(Math.abs(((childAt.getLeft() + childAt.getRight()) / 2.0f) - width) / (recyclerView.getWidth() / 2.0f), 1.0f);
            float f = 1.0f - (0.39999998f * min);
            childAt.setScaleX(f);
            childAt.setScaleY(f);
            childAt.setAlpha(1.0f - (0.7f * min));
            childAt.setTranslationZ((1.0f - min) * 10.0f);
        }
    }

    public final void applyInitialTransformations(final RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.profile.components.CarouselScrollListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CarouselScrollListener.this.updateItemTransformations(recyclerView);
            }
        });
    }
}
