package com.lolaspeak.lolaspeak.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ScalingAmplitudeImageView.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0007J\u0006\u0010\u0014\u001a\u00020\u0012J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\u0006\u0010\u0016\u001a\u00020\u0012J\b\u0010\u0017\u001a\u00020\u0012H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ScalingAmplitudeImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "amplitudeAnimator", "Landroid/animation/ValueAnimator;", "volume", "", "previousVolume", "calculateNormalizedAmplitude", "rawValue", "setAmplitude", "", "value", "startAnimation", "createAnimator", "stopAnimation", "resetVisualAppearance", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ScalingAmplitudeImageView extends AppCompatImageView {
    public static final long ANIMATION_DURATION = 100;
    private static final float LOG_VALUE_AT_MIN_THRESHOLD = 2.6998f;
    private static final float MAX_EXPECTED_LOG_VALUE_FROM_ZERO = 4.515f;
    private static final int MIN_AMPLITUDE_THRESHOLD = 500;
    private ValueAnimator amplitudeAnimator;
    private float previousVolume;
    private float volume;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScalingAmplitudeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ScalingAmplitudeImageView scalingAmplitudeImageView = this;
        if (scalingAmplitudeImageView.isLaidOut() && !scalingAmplitudeImageView.isLayoutRequested()) {
            setTranslationY(getHeight() / 2.0f);
        } else {
            scalingAmplitudeImageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.components.ScalingAmplitudeImageView$special$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    ScalingAmplitudeImageView.this.setTranslationY(r0.getHeight() / 2.0f);
                }
            });
        }
    }

    public /* synthetic */ ScalingAmplitudeImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final float calculateNormalizedAmplitude(int rawValue) {
        if (rawValue < 500) {
            return 0.0f;
        }
        return RangesKt.coerceIn((((float) Math.log10(rawValue + 1)) - LOG_VALUE_AT_MIN_THRESHOLD) / 1.8151999f, 0.0f, 1.0f);
    }

    public final void setAmplitude(int value) {
        float calculateNormalizedAmplitude = calculateNormalizedAmplitude(value);
        this.volume = calculateNormalizedAmplitude;
        if (this.amplitudeAnimator != null) {
            float coerceIn = RangesKt.coerceIn(calculateNormalizedAmplitude - this.previousVolume, -0.2f, 0.2f);
            if (coerceIn > 0.0f) {
                ValueAnimator valueAnimator = this.amplitudeAnimator;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = this.amplitudeAnimator;
                if (valueAnimator2 != null) {
                    float f = this.previousVolume;
                    valueAnimator2.setFloatValues(f, coerceIn + f);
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
                valueAnimator5.setFloatValues(this.previousVolume, this.volume);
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
        ofFloat.setDuration(100L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.ScalingAmplitudeImageView$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ScalingAmplitudeImageView.createAnimator$lambda$0$0(ScalingAmplitudeImageView.this, valueAnimator);
            }
        });
        ofFloat.start();
        this.amplitudeAnimator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createAnimator$lambda$0$0(ScalingAmplitudeImageView scalingAmplitudeImageView, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        scalingAmplitudeImageView.setTranslationY((scalingAmplitudeImageView.getHeight() / 2.0f) * (1 - floatValue));
        scalingAmplitudeImageView.previousVolume = floatValue;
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
        setTranslationY(getHeight() / 2.0f);
    }
}
