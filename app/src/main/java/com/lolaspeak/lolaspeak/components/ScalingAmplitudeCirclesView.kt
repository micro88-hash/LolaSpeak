package com.lolaspeak.lolaspeak.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;

/* compiled from: ScalingAmplitudeCirclesView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ScalingAmplitudeCirclesView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "sizeDifference", "context_min_size", "context_max_size", "views", "", "Landroid/view/View;", "amplitudeAnimator", "Landroid/animation/ValueAnimator;", "volume", "", "previousVolume", "setAmplitude", "", "value", "startAnimation", "createAnimator", "stopAnimation", "resetVisualAppearance", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ScalingAmplitudeCirclesView extends FrameLayout {
    private static final long ANIMATION_DURATION = 300;
    private static final int MIN_AMPLITUDE = 500;
    private ValueAnimator amplitudeAnimator;
    private final int maxSize;
    private int minSize;
    private float previousVolume;
    private int sizeDifference;
    private final List<View> views;
    private float volume;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeCirclesView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeCirclesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeCirclesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setClipChildren(false);
        setClipToPadding(false);
        this.minSize = UIHelper.dip2px(context, 72.0f);
        this.sizeDifference = UIHelper.dip2px(context, 48.0f);
        int i2 = R.layout.scaling_amplitude_circles_view;
        int[] ScalingAmplitudeCirclesView = R.styleable.ScalingAmplitudeCirclesView;
        Intrinsics.checkNotNullExpressionValue(ScalingAmplitudeCirclesView, "ScalingAmplitudeCirclesView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ScalingAmplitudeCirclesView, i, 0);
        this.minSize = RangesKt.coerceAtLeast(obtainStyledAttributes.getDimensionPixelSize(R.styleable.ScalingAmplitudeCirclesView_minCircleSize, this.minSize), 1);
        this.sizeDifference = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ScalingAmplitudeCirclesView_sizeDifference, this.sizeDifference);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.ScalingAmplitudeCirclesView_circleLayout, i2);
        obtainStyledAttributes.recycle();
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = this;
        LayoutInflater.from(context).inflate(resourceId, scalingAmplitudeCirclesView);
        List<View> list = SequencesKt.toList(ViewGroupKt.getChildren(scalingAmplitudeCirclesView));
        this.views = list;
        this.maxSize = this.minSize + (list.size() * this.sizeDifference);
        for (View view : list) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.minSize;
                layoutParams.height = this.minSize;
                view.setLayoutParams(layoutParams);
                view.setPivotX(this.minSize / 2.0f);
                view.setPivotY(this.minSize / 2.0f);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        resetVisualAppearance();
    }

    public /* synthetic */ ScalingAmplitudeCirclesView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setAmplitude(int value) {
        if (this.amplitudeAnimator != null) {
            float log10 = (20 * ((float) Math.log10(RangesKt.coerceAtLeast(value - 500, 1) / 32767.0f))) + 40;
            this.volume = log10;
            if (Float.isNaN(log10) || this.volume < 0.0f) {
                this.volume = 0.0f;
            }
            if (this.volume > this.previousVolume) {
                ValueAnimator valueAnimator = this.amplitudeAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.amplitudeAnimator;
                if (valueAnimator2 != null) {
                    valueAnimator2.setFloatValues(this.previousVolume, this.volume);
                }
                ValueAnimator valueAnimator3 = this.amplitudeAnimator;
                if (valueAnimator3 != null) {
                    valueAnimator3.start();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator4 = this.amplitudeAnimator;
            if (valueAnimator4 != null) {
                valueAnimator4.cancel();
            }
            ValueAnimator valueAnimator5 = this.amplitudeAnimator;
            if (valueAnimator5 != null) {
                valueAnimator5.setFloatValues(this.previousVolume, 0.0f);
            }
            ValueAnimator valueAnimator6 = this.amplitudeAnimator;
            if (valueAnimator6 != null) {
                valueAnimator6.start();
            }
        }
    }

    public final void startAnimation() {
        stopAnimation();
        createAnimator();
    }

    private final void createAnimator() {
        this.previousVolume = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.volume);
        this.amplitudeAnimator = ofFloat;
        Intrinsics.checkNotNull(ofFloat);
        ofFloat.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimator = this.amplitudeAnimator;
        Intrinsics.checkNotNull(valueAnimator);
        valueAnimator.setDuration(ANIMATION_DURATION);
        ValueAnimator valueAnimator2 = this.amplitudeAnimator;
        Intrinsics.checkNotNull(valueAnimator2);
        valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator3) {
                ScalingAmplitudeCirclesView.createAnimator$lambda$0(ScalingAmplitudeCirclesView.this, valueAnimator3);
            }
        });
        ValueAnimator valueAnimator3 = this.amplitudeAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAnimator$lambda$0(ScalingAmplitudeCirclesView scalingAmplitudeCirclesView, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        int min = Math.min(scalingAmplitudeCirclesView.minSize + ((int) ((floatValue / 5) * scalingAmplitudeCirclesView.sizeDifference)), scalingAmplitudeCirclesView.maxSize);
        int i = 0;
        for (Object obj : scalingAmplitudeCirclesView.views) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            int max = Math.max(min - (i * scalingAmplitudeCirclesView.sizeDifference), scalingAmplitudeCirclesView.minSize);
            int i3 = scalingAmplitudeCirclesView.minSize;
            float f = i3 > 0 ? max / i3 : 1.0f;
            view.setScaleX(f);
            view.setScaleY(f);
            i = i2;
        }
        scalingAmplitudeCirclesView.previousVolume = floatValue;
    }

    public final void stopAnimation() {
        ValueAnimator valueAnimator = this.amplitudeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.amplitudeAnimator = null;
        resetVisualAppearance();
    }

    private final void resetVisualAppearance() {
        for (View view : this.views) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }
}
