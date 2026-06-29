package com.lolaspeak.lolaspeak.components;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.RewardProgressComponentBinding;
import io.sentry.Session;
import io.sentry.profilemeasurements.ProfileMeasurement;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: RewardProgress.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0002()B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001b\u001a\u00020\u001cH\u0003J\u001c\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010 \u001a\u00020\u001fH\u0002J\u0010\u0010!\u001a\u00020\u001c2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010'\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016¨\u0006*"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/RewardProgress;", "Landroid/widget/FrameLayout;", "Landroid/animation/Animator$AnimatorListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/RewardProgressComponentBinding;", "_progress", "listener", "Lcom/lolaspeak/lolaspeak/components/RewardProgress$OnRewardProgressListener;", "parentWasNotified", "", "duration", "getDuration", "()I", "setDuration", "(I)V", "value", "progress", "getProgress", "setProgress", "onProgressChanged", "", "getPositionOfProgress", "Lkotlin/Pair;", "", "percent", "setListener", "onAnimationStart", "p0", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "Companion", "OnRewardProgressListener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RewardProgress extends FrameLayout implements Animator.AnimatorListener {
    public static final String TAG = "ReviewProgress";
    private int _progress;
    private final RewardProgressComponentBinding binding;
    private int duration;
    private OnRewardProgressListener listener;
    private boolean parentWasNotified;

    /* compiled from: RewardProgress.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/RewardProgress$OnRewardProgressListener;", "", "onProgressAnimationEnd", "", "x", "", "y", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnRewardProgressListener {
        void onProgressAnimationEnd(double x, double y);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardProgress(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RewardProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        RewardProgressComponentBinding inflate = RewardProgressComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.duration = 1000;
        int[] RewardProgress = R.styleable.RewardProgress;
        Intrinsics.checkNotNullExpressionValue(RewardProgress, "RewardProgress");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, RewardProgress, i, 0);
        String string = obtainStyledAttributes.getString(R.styleable.RewardProgress_progressDescription);
        TextView textView = inflate.progressDescription;
        if (string == null) {
            string = context.getString(R.string.screen_reward_practice_correct);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView.setText(string);
        Drawable drawable = obtainStyledAttributes.getDrawable(R.styleable.RewardProgress_progressDrawable);
        drawable = drawable == null ? ContextCompat.getDrawable(context, R.drawable.bg_oscar_progress) : drawable;
        inflate.progressBar.setProgressDrawable(drawable);
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 || intrinsicHeight > 0) {
                ProgressBar progressBar = inflate.progressBar;
                Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
                ProgressBar progressBar2 = progressBar;
                ViewGroup.LayoutParams layoutParams = progressBar2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = intrinsicWidth;
                    layoutParams.height = intrinsicHeight;
                    progressBar2.setLayoutParams(layoutParams);
                    requestLayout();
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ RewardProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final int getDuration() {
        return this.duration;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    /* renamed from: getProgress, reason: from getter */
    public final int get_progress() {
        return this._progress;
    }

    public final void setProgress(int i) {
        if (i < 0 || i == this._progress) {
            OnRewardProgressListener onRewardProgressListener = this.listener;
            if (onRewardProgressListener != null) {
                Pair<Double, Double> positionOfProgress = getPositionOfProgress(this._progress);
                onRewardProgressListener.onProgressAnimationEnd(positionOfProgress.getFirst().doubleValue(), positionOfProgress.getSecond().doubleValue());
            }
            this.binding.progressLabel.setText(String.valueOf(this._progress));
            return;
        }
        this._progress = i;
        onProgressChanged();
    }

    private final void onProgressChanged() {
        this.parentWasNotified = false;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.binding.progressBar, "progress", this.binding.progressBar.getProgress(), this._progress * 1000);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.RewardProgress$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                RewardProgress.onProgressChanged$lambda$0(RewardProgress.this, valueAnimator);
            }
        });
        ofInt.setDuration(this.duration);
        ofInt.addListener(this);
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProgressChanged$lambda$0(RewardProgress rewardProgress, ValueAnimator animationListener) {
        Intrinsics.checkNotNullParameter(animationListener, "animationListener");
        Intrinsics.checkNotNull(animationListener.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
        float intValue = ((Integer) r5).intValue() / 1000.0f;
        rewardProgress.binding.progressLabel.setText(String.valueOf(MathKt.roundToInt(intValue)));
        int i = rewardProgress._progress;
        if (intValue < i - 2 || rewardProgress.parentWasNotified) {
            return;
        }
        rewardProgress.parentWasNotified = true;
        OnRewardProgressListener onRewardProgressListener = rewardProgress.listener;
        if (onRewardProgressListener != null) {
            Pair<Double, Double> positionOfProgress = rewardProgress.getPositionOfProgress(i);
            onRewardProgressListener.onProgressAnimationEnd(positionOfProgress.getFirst().doubleValue(), positionOfProgress.getSecond().doubleValue());
        }
    }

    private final Pair<Double, Double> getPositionOfProgress(double percent) {
        double d = 90 - ((percent * 360) / 100);
        double d2 = 1;
        double d3 = this.binding.progressBar.getLayoutParams().width / 2;
        return new Pair<>(Double.valueOf((Math.cos(Math.toRadians(d)) + d2) * d3), Double.valueOf((d2 - Math.sin(Math.toRadians(d))) * d3));
    }

    public final void setListener(OnRewardProgressListener listener) {
        this.listener = listener;
    }
}
