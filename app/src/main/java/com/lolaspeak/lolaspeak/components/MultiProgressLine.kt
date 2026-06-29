package com.lolaspeak.lolaspeak.components;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.media3.extractor.AacUtil;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.flexbox.FlexboxLayout;
import com.lolaspeak.lolaspeak.databinding.MultiProgressLineBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import io.sentry.Session;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MultiProgressLine.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0007H\u0007J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/MultiProgressLine;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/MultiProgressLineBinding;", "children", "", "Landroid/widget/ProgressBar;", "[Landroid/widget/ProgressBar;", "setProgress", "", "idx", "progress", "configure", "count", "setupView", "view", "Landroid/view/View;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MultiProgressLine extends LinearLayout {
    public static final String TAG = "MultiProgressLine";
    private final MultiProgressLineBinding binding;
    private ProgressBar[] children;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiProgressLine(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiProgressLine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiProgressLine(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MultiProgressLineBinding inflate = MultiProgressLineBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.children = new ProgressBar[0];
    }

    public /* synthetic */ MultiProgressLine(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setProgress(int idx, int progress) {
        if (idx >= 0) {
            ProgressBar[] progressBarArr = this.children;
            if (idx > progressBarArr.length - 1) {
                return;
            }
            for (IndexedValue indexedValue : ArraysKt.withIndex(progressBarArr)) {
                if (indexedValue.getIndex() < idx) {
                    ((ProgressBar) indexedValue.getValue()).setProgress(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND);
                } else if (indexedValue.getIndex() == idx) {
                    ((ProgressBar) indexedValue.getValue()).setProgress(progress);
                } else {
                    ((ProgressBar) indexedValue.getValue()).setProgress(0);
                }
            }
        }
    }

    public final void configure(int count) {
        ArrayList arrayList = new ArrayList();
        if (1 <= count) {
            int i = 1;
            while (true) {
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
                progressBar.setId(i);
                Resources.Theme newTheme = getResources().newTheme();
                Intrinsics.checkNotNullExpressionValue(newTheme, "newTheme(...)");
                newTheme.applyStyle(R.attr.progressBarStyleHorizontal, true);
                progressBar.setProgressDrawable(getResources().getDrawable(com.lolaspeak.lolaspeak.R.drawable.multi_progress_drawable, newTheme));
                progressBar.setMax(AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND);
                arrayList.add(progressBar);
                ProgressBar progressBar2 = progressBar;
                this.binding.multiplyProgressContainer.addView(progressBar2);
                setupView(progressBar2);
                if (i == count) {
                    break;
                } else {
                    i++;
                }
            }
        }
        this.children = (ProgressBar[]) arrayList.toArray(new ProgressBar[0]);
    }

    private final void setupView(View view) {
        view.setBackgroundColor(-1);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.flexbox.FlexboxLayout.LayoutParams");
        FlexboxLayout.LayoutParams layoutParams2 = (FlexboxLayout.LayoutParams) layoutParams;
        layoutParams2.height = -1;
        layoutParams2.width = -1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams2.setMarginStart(UIHelper.dip2px(context, 4.0f));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        layoutParams2.setMarginEnd(UIHelper.dip2px(context2, 4.0f));
        view.setLayoutParams(layoutParams2);
    }
}
