package com.lolaspeak.lolaspeak.components;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.lolaspeak.lolaspeak.databinding.PronunciationProgressComponentBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationProgress.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0018\u001a\u00020\u0019H\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PronunciationProgress;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PronunciationProgressComponentBinding;", "progressAnimation", "Landroid/animation/ObjectAnimator;", "_progress", "duration", "getDuration", "()I", "setDuration", "(I)V", "value", "progress", "getProgress", "setProgress", "onProgressChanged", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PronunciationProgress extends LinearLayout {
    private int _progress;
    private final PronunciationProgressComponentBinding binding;
    private int duration;
    private ObjectAnimator progressAnimation;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PronunciationProgress(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PronunciationProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PronunciationProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        PronunciationProgressComponentBinding inflate = PronunciationProgressComponentBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.duration = 1000;
        inflate.getRoot().setBackground(BackgroundFactory.INSTANCE.normalTextInput(context, 58.0f, 1.0f));
    }

    public /* synthetic */ PronunciationProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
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
            BitmapShaderTextView bitmapShaderTextView = this.binding.progressLabel;
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            boolean isRtl = ResourcesExtKt.isRtl(resources);
            int i2 = this._progress;
            bitmapShaderTextView.setText((isRtl ? new StringBuilder("%").append(i2) : new StringBuilder().append(i2).append("%")).toString());
            return;
        }
        this._progress = i;
        onProgressChanged();
    }

    private final void onProgressChanged() {
        ObjectAnimator objectAnimator = this.progressAnimation;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this.binding.progressBar, "progress", this.binding.progressBar.getProgress(), this._progress * 1000);
        this.progressAnimation = ofInt;
        if (ofInt != null) {
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.PronunciationProgress$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    PronunciationProgress.onProgressChanged$lambda$0(PronunciationProgress.this, valueAnimator);
                }
            });
        }
        ObjectAnimator objectAnimator2 = this.progressAnimation;
        if (objectAnimator2 != null) {
            objectAnimator2.setDuration(this.duration);
        }
        ObjectAnimator objectAnimator3 = this.progressAnimation;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onProgressChanged$lambda$0(PronunciationProgress pronunciationProgress, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue() / 1000;
        BitmapShaderTextView bitmapShaderTextView = pronunciationProgress.binding.progressLabel;
        Resources resources = pronunciationProgress.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        bitmapShaderTextView.setText((ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(intValue) : new StringBuilder().append(intValue).append("%")).toString());
    }
}
