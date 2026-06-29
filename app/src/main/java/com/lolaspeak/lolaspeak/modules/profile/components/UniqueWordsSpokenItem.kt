package com.lolaspeak.lolaspeak.modules.profile.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientProgress;
import com.lolaspeak.lolaspeak.databinding.UniqueWordsSpokenItemBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UniqueWordsSpokenItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/profile/components/UniqueWordsSpokenItem;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/UniqueWordsSpokenItemBinding;", "setData", "", "value", "total", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UniqueWordsSpokenItem extends FrameLayout {
    private final UniqueWordsSpokenItemBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniqueWordsSpokenItem(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UniqueWordsSpokenItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UniqueWordsSpokenItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UniqueWordsSpokenItemBinding inflate = UniqueWordsSpokenItemBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        int[] UniqueWordsSpokenItem = R.styleable.UniqueWordsSpokenItem;
        Intrinsics.checkNotNullExpressionValue(UniqueWordsSpokenItem, "UniqueWordsSpokenItem");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, UniqueWordsSpokenItem, i, 0);
        inflate.itemLabel.setText(obtainStyledAttributes.getString(R.styleable.UniqueWordsSpokenItem_itemLabel));
        inflate.itemProgress.setGradientDrawable(obtainStyledAttributes.getResourceId(R.styleable.UniqueWordsSpokenItem_itemProgressDrawable, 0));
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ UniqueWordsSpokenItem(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(int value, int total) {
        this.binding.itemValue.setText(String.valueOf(value));
        this.binding.itemTotal.setText(String.valueOf(total));
        GradientProgress itemProgress = this.binding.itemProgress;
        Intrinsics.checkNotNullExpressionValue(itemProgress, "itemProgress");
        GradientProgress.setProgress$default(itemProgress, (value / total) * 100, 1000L, null, 4, null);
    }
}
