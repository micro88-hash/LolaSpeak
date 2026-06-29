package com.lolaspeak.lolaspeak.modules.halloffame.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.HallOfFameAchievementsContainerBinding;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HallOfFameAchievementsContainer.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0019\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ$\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/halloffame/components/HallOfFameAchievementsContainer;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/HallOfFameAchievementsContainerBinding;", "headerClickListener", "Lkotlin/Function0;", "", "value", "", "headerText", "getHeaderText", "()Ljava/lang/CharSequence;", "setHeaderText", "(Ljava/lang/CharSequence;)V", "descriptionText", "getDescriptionText", "setDescriptionText", "setOnHeaderClickListener", "listener", "addView", "child", "Landroid/view/View;", "index", "params", "Landroid/view/ViewGroup$LayoutParams;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HallOfFameAchievementsContainer extends FrameLayout {
    private final HallOfFameAchievementsContainerBinding binding;
    private Function0<Unit> headerClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HallOfFameAchievementsContainer(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HallOfFameAchievementsContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HallOfFameAchievementsContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        HallOfFameAchievementsContainerBinding inflate = HallOfFameAchievementsContainerBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        inflate.headerContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.halloffame.components.HallOfFameAchievementsContainer$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HallOfFameAchievementsContainer._init_$lambda$0(HallOfFameAchievementsContainer.this, view);
            }
        });
        int[] HallOfFameAchievementsContainer = R.styleable.HallOfFameAchievementsContainer;
        Intrinsics.checkNotNullExpressionValue(HallOfFameAchievementsContainer, "HallOfFameAchievementsContainer");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, HallOfFameAchievementsContainer, i, 0);
        inflate.headerTextView.setText(obtainStyledAttributes.getString(R.styleable.HallOfFameAchievementsContainer_headerText));
        inflate.descriptionTextView.setText(obtainStyledAttributes.getString(R.styleable.HallOfFameAchievementsContainer_descriptionText));
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ HallOfFameAchievementsContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(HallOfFameAchievementsContainer hallOfFameAchievementsContainer, View view) {
        Function0<Unit> function0 = hallOfFameAchievementsContainer.headerClickListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final CharSequence getHeaderText() {
        CharSequence text = this.binding.headerTextView.getText();
        return text == null ? "" : text;
    }

    public final void setHeaderText(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.headerTextView.setText(value);
    }

    public final CharSequence getDescriptionText() {
        CharSequence text = this.binding.descriptionTextView.getText();
        return text == null ? "" : text;
    }

    public final void setDescriptionText(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.descriptionTextView.setText(value);
    }

    public final void setOnHeaderClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.headerClickListener = listener;
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        HallOfFameAchievementsContainerBinding hallOfFameAchievementsContainerBinding = this.binding;
        if (hallOfFameAchievementsContainerBinding == null) {
            super.addView(child, index, params);
        } else {
            hallOfFameAchievementsContainerBinding.contentContainer.addView(child, index, params);
        }
    }
}
