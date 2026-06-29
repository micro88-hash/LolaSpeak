package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.DiscreteArcProgressBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DiscreteArcProgress.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u0011\u001a\u00020\u0007J \u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00072\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/DiscreteArcProgress;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/DiscreteArcProgressBinding;", "setLabel", "", "text", "", "setIcon", "drawableResource", "setProgress", "value", "onAnimationComplete", "Lkotlin/Function0;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DiscreteArcProgress extends ConstraintLayout {
    private static final long FADE_ANIMATION_DURATION = 400;
    private final DiscreteArcProgressBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteArcProgress(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DiscreteArcProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscreteArcProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        DiscreteArcProgressBinding inflate = DiscreteArcProgressBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        int[] DiscreteArcProgress = R.styleable.DiscreteArcProgress;
        Intrinsics.checkNotNullExpressionValue(DiscreteArcProgress, "DiscreteArcProgress");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DiscreteArcProgress, i, 0);
        setLabel(obtainStyledAttributes.getString(R.styleable.DiscreteArcProgress_dapLabel));
        setIcon(obtainStyledAttributes.getResourceId(R.styleable.DiscreteArcProgress_dapIcon, 0));
        setProgress$default(this, obtainStyledAttributes.getInt(R.styleable.DiscreteArcProgress_dapValue, 0), null, 2, null);
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ DiscreteArcProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setLabel(String text) {
        TextView textView = this.binding.label;
        if (text == null) {
            text = "";
        }
        textView.setText(text);
    }

    public final void setIcon(int drawableResource) {
        this.binding.icon.setImageResource(drawableResource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setProgress$default(DiscreteArcProgress discreteArcProgress, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        discreteArcProgress.setProgress(i, function0);
    }

    public final void setProgress(int value, final Function0<Unit> onAnimationComplete) {
        int i = 0;
        List listOf = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.discrete_progress_1), Integer.valueOf(R.drawable.discrete_progress_2), Integer.valueOf(R.drawable.discrete_progress_3), Integer.valueOf(R.drawable.discrete_progress_4)});
        this.binding.progressContainer.removeAllViews();
        while (i < value) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(((Number) listOf.get(i)).intValue());
            imageView.setAlpha(0.0f);
            this.binding.progressContainer.addView(imageView);
            i++;
            imageView.animate().alpha(1.0f).setStartDelay(i * FADE_ANIMATION_DURATION).setDuration(FADE_ANIMATION_DURATION).withLayer().start();
        }
        postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.DiscreteArcProgress$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DiscreteArcProgress.setProgress$lambda$0(Function0.this);
            }
        }, value * FADE_ANIMATION_DURATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setProgress$lambda$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
    }
}
