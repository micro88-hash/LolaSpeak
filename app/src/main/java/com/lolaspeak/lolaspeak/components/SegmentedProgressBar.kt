package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;

/* compiled from: SegmentedProgressBar.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0014\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010\u0015\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0016\u001a\u00020\u0012H\u0002J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/SegmentedProgressBar;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "maxSegments", "progress", "segmentSpacing", "normalBackground", "Landroid/graphics/drawable/Drawable;", "currentBackground", "passedBackground", "setNormalBackground", "", "drawable", "setCurrentBackground", "setPassedBackground", "refreshSegmentBackgrounds", "initialize", "createSegments", "setProgress", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SegmentedProgressBar extends LinearLayout {
    private Drawable currentBackground;
    private int maxSegments;
    private Drawable normalBackground;
    private Drawable passedBackground;
    private int progress;
    private int segmentSpacing;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentedProgressBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SegmentedProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        int[] SegmentedProgressBar = R.styleable.SegmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(SegmentedProgressBar, "SegmentedProgressBar");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, SegmentedProgressBar, 0, 0);
        this.segmentSpacing = obtainStyledAttributes.getDimensionPixelSize(R.styleable.SegmentedProgressBar_segmentSpacing, UIHelper.dip2px(context, 4.0f));
        obtainStyledAttributes.recycle();
        int i2 = this.segmentSpacing;
        setPadding((-i2) / 2, 0, (-i2) / 2, 0);
    }

    public /* synthetic */ SegmentedProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setNormalBackground(Drawable drawable) {
        this.normalBackground = drawable;
        refreshSegmentBackgrounds();
    }

    public final void setCurrentBackground(Drawable drawable) {
        this.currentBackground = drawable;
        refreshSegmentBackgrounds();
    }

    public final void setPassedBackground(Drawable drawable) {
        this.passedBackground = drawable;
        refreshSegmentBackgrounds();
    }

    private final void refreshSegmentBackgrounds() {
        if (this.maxSegments > 0) {
            setProgress(this.progress);
        }
    }

    public static /* synthetic */ void initialize$default(SegmentedProgressBar segmentedProgressBar, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        segmentedProgressBar.initialize(i, i2);
    }

    public final void initialize(int maxSegments, int progress) {
        this.maxSegments = maxSegments;
        this.progress = progress;
        createSegments();
        setProgress(progress);
    }

    private final void createSegments() {
        removeAllViews();
        int i = this.maxSegments;
        for (int i2 = 0; i2 < i; i2++) {
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            }
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            LinearLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.weight = 1.0f;
            layoutParams3.setMarginStart(this.segmentSpacing / 2);
            layoutParams3.setMarginEnd(this.segmentSpacing / 2);
            view.setLayoutParams(layoutParams2);
            Drawable drawable = this.normalBackground;
            if (drawable != null) {
                view.setBackground(drawable);
            } else {
                view.setBackgroundResource(R.drawable.segmented_progress_bar_segment_normal);
            }
            addView(view);
        }
    }

    public final void setProgress(int progress) {
        int i = this.maxSegments;
        if (progress >= i) {
            this.progress = i;
        } else if (progress < 0) {
            this.progress = 0;
        }
        List list = SequencesKt.toList(ViewGroupKt.getChildren(this));
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = progress - 1;
            if (i2 > i3) {
                if (this.normalBackground != null) {
                    ((View) list.get(i2)).setBackground(this.normalBackground);
                } else {
                    ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_normal);
                }
            } else if (i2 == i3) {
                if (this.currentBackground != null) {
                    ((View) list.get(i2)).setBackground(this.currentBackground);
                } else {
                    ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_current);
                }
            } else if (this.passedBackground != null) {
                ((View) list.get(i2)).setBackground(this.passedBackground);
            } else {
                ((View) list.get(i2)).setBackgroundResource(R.drawable.segmented_progress_bar_segment_passed);
            }
        }
    }
}
