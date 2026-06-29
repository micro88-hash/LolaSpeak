package com.lolaspeak.lolaspeak.modules.profile.components;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.profile.adapters.HallOfFameCarouselAdapter;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HallOfFameCarouselComponent.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u0014\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u000fJ\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/components/HallOfFameCarouselComponent;", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;)V", "adapter", "Lcom/lolaspeak/lolaspeak/modules/profile/adapters/HallOfFameCarouselAdapter;", "scrollListener", "Lcom/lolaspeak/lolaspeak/modules/profile/components/CarouselScrollListener;", "snapHelper", "Landroidx/recyclerview/widget/LinearSnapHelper;", "value", "Lkotlin/Function1;", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "", "onItemClick", "getOnItemClick", "()Lkotlin/jvm/functions/Function1;", "setOnItemClick", "(Lkotlin/jvm/functions/Function1;)V", "setupRecyclerView", "setItems", "items", "", "scrollToNext", "scrollToPrevious", "smoothScrollToPosition", "position", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameCarouselComponent {
    private final HallOfFameCarouselAdapter adapter;
    private final RecyclerView recyclerView;
    private final CarouselScrollListener scrollListener;
    private final LinearSnapHelper snapHelper;

    public HallOfFameCarouselComponent(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        this.adapter = new HallOfFameCarouselAdapter();
        this.scrollListener = new CarouselScrollListener();
        this.snapHelper = new LinearSnapHelper();
        setupRecyclerView();
    }

    public final Function1<AchievementItem, Unit> getOnItemClick() {
        return this.adapter.getOnItemClick();
    }

    public final void setOnItemClick(Function1<? super AchievementItem, Unit> function1) {
        this.adapter.setOnItemClick(function1);
    }

    private final void setupRecyclerView() {
        final Context context = this.recyclerView.getContext();
        this.recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent$setupRecyclerView$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
                super.calculateExtraLayoutSpace(state, extraLayoutSpace);
                extraLayoutSpace[0] = extraLayoutSpace[0] / 3;
                extraLayoutSpace[1] = extraLayoutSpace[1] / 3;
            }
        });
        try {
            Field declaredField = RecyclerView.class.getDeclaredField("mMaxFlingVelocity");
            declaredField.setAccessible(true);
            declaredField.setInt(this.recyclerView, declaredField.getInt(this.recyclerView) / 3);
        } catch (Exception unused) {
        }
        Intrinsics.checkNotNull(context);
        int dip2px = (context.getResources().getDisplayMetrics().widthPixels - UIHelper.dip2px(context, 180.0f)) / 2;
        this.recyclerView.setPadding(dip2px, 0, dip2px, 0);
        this.recyclerView.addItemDecoration(new CarouselItemDecoration(UIHelper.dip2px(context, -70.0f)));
        this.recyclerView.setAdapter(this.adapter);
        this.snapHelper.attachToRecyclerView(this.recyclerView);
        this.recyclerView.addOnScrollListener(this.scrollListener);
        this.scrollListener.applyInitialTransformations(this.recyclerView);
    }

    public final void setItems(List<AchievementItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.adapter.setItems(items);
        if (items.isEmpty()) {
            return;
        }
        this.recyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HallOfFameCarouselComponent.setItems$lambda$0(HallOfFameCarouselComponent.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$0(final HallOfFameCarouselComponent hallOfFameCarouselComponent) {
        hallOfFameCarouselComponent.recyclerView.scrollToPosition(hallOfFameCarouselComponent.adapter.getCenterPosition() + 1);
        hallOfFameCarouselComponent.recyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HallOfFameCarouselComponent.setItems$lambda$0$0(HallOfFameCarouselComponent.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItems$lambda$0$0(HallOfFameCarouselComponent hallOfFameCarouselComponent) {
        int[] calculateDistanceToFinalSnap;
        RecyclerView.LayoutManager layoutManager = hallOfFameCarouselComponent.recyclerView.getLayoutManager();
        View findSnapView = hallOfFameCarouselComponent.snapHelper.findSnapView(layoutManager);
        if (findSnapView != null && layoutManager != null && (calculateDistanceToFinalSnap = hallOfFameCarouselComponent.snapHelper.calculateDistanceToFinalSnap(layoutManager, findSnapView)) != null) {
            hallOfFameCarouselComponent.recyclerView.scrollBy(calculateDistanceToFinalSnap[0], calculateDistanceToFinalSnap[1]);
        }
        hallOfFameCarouselComponent.scrollListener.applyInitialTransformations(hallOfFameCarouselComponent.recyclerView);
    }

    public final void scrollToNext() {
        View findSnapView;
        int position;
        RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
        if (layoutManager == null || (findSnapView = this.snapHelper.findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(findSnapView)) == -1) {
            return;
        }
        smoothScrollToPosition(position + 1);
    }

    public final void scrollToPrevious() {
        View findSnapView;
        int position;
        RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
        if (layoutManager == null || (findSnapView = this.snapHelper.findSnapView(layoutManager)) == null || (position = layoutManager.getPosition(findSnapView)) == -1 || position <= 0) {
            return;
        }
        smoothScrollToPosition(position - 1);
    }

    private final void smoothScrollToPosition(int position) {
        RecyclerView.LayoutManager layoutManager = this.recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        final Context context = this.recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.lolaspeak.lolaspeak.modules.profile.components.HallOfFameCarouselComponent$smoothScrollToPosition$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }
        };
        linearSmoothScroller.setTargetPosition(position);
        linearLayoutManager.startSmoothScroll(linearSmoothScroller);
    }
}
