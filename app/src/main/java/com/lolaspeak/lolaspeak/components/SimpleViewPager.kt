package com.lolaspeak.lolaspeak.components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SimpleViewPager.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\rJ\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\"\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002J \u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0\u0011X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/SimpleViewPager;", "T", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "currentItemIndex", "items", "", "currentView", "Landroid/view/View;", "itemBinder", "Lkotlin/Function2;", "getItemBinder", "()Lkotlin/jvm/functions/Function2;", "setItems", "", "data", "nextItem", "previousItem", "displayItem", "index", "animate", "", "toLeft", "animateTransition", "oldView", "newView", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class SimpleViewPager<T> extends FrameLayout {
    private int currentItemIndex;
    private View currentView;
    private List<? extends T> items;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleViewPager(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleViewPager(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    protected abstract Function2<T, Context, View> getItemBinder();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleViewPager(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.items = CollectionsKt.emptyList();
    }

    public /* synthetic */ SimpleViewPager(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setItems(List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.items = data;
        int i = 0;
        if (data.isEmpty()) {
            this.currentItemIndex = 0;
            removeAllViews();
            this.currentView = null;
            return;
        }
        Object orNull = CollectionsKt.getOrNull(this.items, this.currentItemIndex);
        if (orNull != null) {
            Integer valueOf = Integer.valueOf(data.indexOf(orNull));
            Integer num = valueOf.intValue() >= 0 ? valueOf : null;
            if (num != null) {
                i = num.intValue();
            }
        }
        int i2 = i;
        this.currentItemIndex = i2;
        displayItem$default(this, i2, false, false, 4, null);
    }

    public final void nextItem() {
        if (this.items.isEmpty()) {
            return;
        }
        displayItem((this.currentItemIndex + 1) % this.items.size(), true, false);
    }

    public final void previousItem() {
        if (this.items.isEmpty()) {
            return;
        }
        int i = this.currentItemIndex;
        if (i - 1 < 0) {
            i = this.items.size();
        }
        displayItem(i - 1, true, true);
    }

    static /* synthetic */ void displayItem$default(SimpleViewPager simpleViewPager, int i, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayItem");
        }
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        simpleViewPager.displayItem(i, z, z2);
    }

    private final void displayItem(int index, boolean animate, boolean toLeft) {
        View view;
        Function2<T, Context, View> itemBinder = getItemBinder();
        T t = this.items.get(index);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view2 = (View) itemBinder.invoke(t, context);
        addView(view2);
        if (animate && (view = this.currentView) != null) {
            Intrinsics.checkNotNull(view);
            animateTransition(view, view2, toLeft);
        } else {
            removeAllViews();
            addView(view2);
        }
        this.currentView = view2;
        this.currentItemIndex = index;
    }

    private final void animateTransition(final View oldView, View newView, boolean toLeft) {
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            toLeft = !toLeft;
        }
        float width = toLeft ? -getWidth() : getWidth();
        newView.setTranslationX(width);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(oldView, "translationX", 0.0f, -width), ObjectAnimator.ofFloat(newView, "translationX", width, 0.0f));
        animatorSet.setDuration(200L);
        animatorSet.addListener(new AnimatorListenerAdapter(this) { // from class: com.lolaspeak.lolaspeak.components.SimpleViewPager$animateTransition$1
            final /* synthetic */ SimpleViewPager<T> this$0;

            {
                this.this$0 = this;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.removeView(oldView);
            }
        });
        animatorSet.start();
    }
}
