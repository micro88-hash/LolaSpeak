package com.lolaspeak.lolaspeak.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.ComponentGradientProgressBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GradientProgress.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ9\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014H\u0002J?\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00122%\b\u0002\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014J\u0010\u0010\u0019\u001a\u00020\u00102\b\b\u0001\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/GradientProgress;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ComponentGradientProgressBinding;", "previousProgress", "", "progress", "drawProgress", "", "duration", "", "onChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "value", "setProgress", "setGradientDrawable", "gradientId", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GradientProgress extends RelativeLayout {
    public static final String TAG = "GradientProgress";
    private final ComponentGradientProgressBinding binding;
    private float previousProgress;
    private float progress;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientProgress(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ComponentGradientProgressBinding inflate = ComponentGradientProgressBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setClipChildren(false);
        setClipToPadding(false);
        int[] GradientProgress = R.styleable.GradientProgress;
        Intrinsics.checkNotNullExpressionValue(GradientProgress, "GradientProgress");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, GradientProgress, i, 0);
        this.progress = obtainStyledAttributes.getFloat(R.styleable.GradientProgress_gpProgress, 0.0f);
        setGradientDrawable(obtainStyledAttributes.getResourceId(R.styleable.GradientProgress_gradientDrawable, R.drawable.background_progress_gradient));
        int dip2px = UIHelper.dip2px(context, obtainStyledAttributes.getFloat(R.styleable.GradientProgress_gpRadius, 2.0f));
        FrameLayout gradientProgressContainer = inflate.gradientProgressContainer;
        Intrinsics.checkNotNullExpressionValue(gradientProgressContainer, "gradientProgressContainer");
        FrameLayout frameLayout = gradientProgressContainer;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = dip2px * 2;
            frameLayout.setLayoutParams(layoutParams);
            float f = dip2px;
            inflate.gradientProgressProgress.setRadius(f);
            inflate.gradientProgressBackground.setRadius(f);
            inflate.gradientProgressBackground.setCardBackgroundColor(obtainStyledAttributes.getColor(R.styleable.GradientProgress_gpBackgroundColor, context.getColor(R.color.interface_int04)));
            obtainStyledAttributes.recycle();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public /* synthetic */ GradientProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void drawProgress$default(GradientProgress gradientProgress, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 0;
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        gradientProgress.drawProgress(j, function1);
    }

    private final void drawProgress(long duration, final Function1<? super Integer, Unit> onChange) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.previousProgress, this.progress);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.GradientProgress$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                GradientProgress.drawProgress$lambda$0(GradientProgress.this, onChange, valueAnimator);
            }
        });
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(duration);
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drawProgress$lambda$0(GradientProgress gradientProgress, Function1 function1, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        float width = gradientProgress.binding.gradientProgressContainer.getWidth();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        float f = (width * floatValue) / 100.0f;
        CardView gradientProgressProgress = gradientProgress.binding.gradientProgressProgress;
        Intrinsics.checkNotNullExpressionValue(gradientProgressProgress, "gradientProgressProgress");
        CardView cardView = gradientProgressProgress;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) f;
            cardView.setLayoutParams(layoutParams);
            if (function1 != null) {
                function1.invoke(Integer.valueOf((int) floatValue));
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setProgress$default(GradientProgress gradientProgress, float f, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        gradientProgress.setProgress(f, j, function1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        if (r3 > 100.0f) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setProgress(float r3, long r4, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r6) {
        /*
            r2 = this;
            float r0 = r2.progress
            r2.previousProgress = r0
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lb
        L9:
            r3 = r0
            goto L12
        Lb:
            r0 = 1120403456(0x42c80000, float:100.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L12
            goto L9
        L12:
            r2.progress = r3
            com.lolaspeak.lolaspeak.components.GradientProgress$$ExternalSyntheticLambda1 r3 = new com.lolaspeak.lolaspeak.components.GradientProgress$$ExternalSyntheticLambda1
            r3.<init>()
            r2.drawProgress(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.components.GradientProgress.setProgress(float, long, kotlin.jvm.functions.Function1):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setProgress$lambda$0(Function1 function1, int i) {
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i));
        }
        return Unit.INSTANCE;
    }

    public final void setGradientDrawable(int gradientId) {
        this.binding.gradient.setBackgroundResource(gradientId);
    }
}
