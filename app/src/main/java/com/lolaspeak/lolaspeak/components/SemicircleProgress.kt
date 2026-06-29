package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.SemicircleProgressBinding;
import io.sentry.SentryLogEvent;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: SemicircleProgress.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0016J(\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007H\u0014J\b\u0010/\u001a\u00020$H\u0002J\u0010\u00100\u001a\u00020$2\u0006\u00101\u001a\u000202H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/SemicircleProgress;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/lolaspeak/lolaspeak/databinding/SemicircleProgressBinding;", "rectF", "Landroid/graphics/RectF;", "paint", "Landroid/graphics/Paint;", "gradient", "Landroid/graphics/LinearGradient;", "progressColor", "progressGradientStartColor", "progressGradientCenterColor", "progressGradientEndColor", "trackColor", "strokeWidth", "", "progress", "getProgress", "()F", "setProgress", "(F)V", "max", "getMax", "()I", "setMax", "(I)V", "applyIndicatorRotation", "", "initByAttributes", "attributes", "Landroid/content/res/TypedArray;", "initPainters", "invalidate", "onSizeChanged", "w", "h", "oldw", "oldh", "initGradientShader", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SemicircleProgress extends FrameLayout {
    private static final int DEFAULT_MAX = 100;
    private static final float DEFAULT_STROKE_WIDTH = 10.0f;
    private final SemicircleProgressBinding binding;
    private LinearGradient gradient;
    private int max;
    private Paint paint;
    private float progress;
    private int progressColor;
    private int progressGradientCenterColor;
    private int progressGradientEndColor;
    private int progressGradientStartColor;
    private final RectF rectF;
    private float strokeWidth;
    private int trackColor;
    private static final int DEFAULT_PROGRESS_COLOR = Color.rgb(215, 255, 25);
    private static final int DEFAULT_TRACK_COLOR = Color.rgb(40, 41, 49);

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SemicircleProgress(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SemicircleProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SemicircleProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        SemicircleProgressBinding inflate = SemicircleProgressBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.rectF = new RectF();
        this.max = 100;
        setWillNotDraw(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.SemicircleProgress, i, 0);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        initByAttributes(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        initPainters();
    }

    public /* synthetic */ SemicircleProgress(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final float getProgress() {
        return this.progress;
    }

    public final void setProgress(float f) {
        if (f >= 0.0f) {
            this.progress = f;
            applyIndicatorRotation();
            invalidate();
        }
    }

    public final int getMax() {
        return this.max;
    }

    public final void setMax(int i) {
        if (i > 0) {
            this.max = i;
            invalidate();
        }
    }

    private final void applyIndicatorRotation() {
        this.binding.indicatorImageView.setRotation((this.progress / this.max) * 180);
    }

    private final void initByAttributes(TypedArray attributes) {
        this.progressColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressColor, DEFAULT_PROGRESS_COLOR);
        this.trackColor = attributes.getColor(R.styleable.SemicircleProgress_spTrackColor, DEFAULT_TRACK_COLOR);
        this.progressGradientStartColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientStart, -1);
        this.progressGradientCenterColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientCenter, -1);
        this.progressGradientEndColor = attributes.getColor(R.styleable.SemicircleProgress_spProgressGradientEnd, -1);
        this.strokeWidth = attributes.getDimension(R.styleable.SemicircleProgress_spStrokeWidth, DEFAULT_STROKE_WIDTH);
        ImageView indicatorImageView = this.binding.indicatorImageView;
        Intrinsics.checkNotNullExpressionValue(indicatorImageView, "indicatorImageView");
        ImageView imageView = indicatorImageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.height = MathKt.roundToInt(this.strokeWidth / 3.0f);
            imageView.setLayoutParams(layoutParams2);
            setMax(attributes.getInt(R.styleable.SemicircleProgress_spMax, 100));
            setProgress(attributes.getFloat(R.styleable.SemicircleProgress_spProgress, 0.0f));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void initPainters() {
        Paint paint = new Paint();
        this.paint = paint;
        Intrinsics.checkNotNull(paint);
        paint.setColor(this.trackColor);
        Paint paint2 = this.paint;
        Intrinsics.checkNotNull(paint2);
        paint2.setAntiAlias(true);
        Paint paint3 = this.paint;
        Intrinsics.checkNotNull(paint3);
        paint3.setStrokeWidth(this.strokeWidth);
        Paint paint4 = this.paint;
        Intrinsics.checkNotNull(paint4);
        paint4.setStyle(Paint.Style.STROKE);
    }

    @Override // android.view.View
    public void invalidate() {
        initPainters();
        super.invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        RectF rectF = this.rectF;
        float f = this.strokeWidth;
        rectF.set(f / 2.0f, f / 2.0f, getWidth() - (this.strokeWidth / 2.0f), getHeight() - (this.strokeWidth / 2.0f));
        initGradientShader();
    }

    private final void initGradientShader() {
        int i;
        int i2;
        float[] fArr;
        int[] iArr;
        if (getWidth() <= 0 || (i = this.progressGradientStartColor) == -1 || (i2 = this.progressGradientEndColor) == -1) {
            return;
        }
        int i3 = this.progressGradientCenterColor;
        if (i3 != -1) {
            fArr = new float[]{0.0f, 0.5f, 1.0f};
            iArr = new int[]{i, i3, i2};
        } else {
            fArr = new float[]{0.0f, 1.0f};
            iArr = new int[]{i, i2};
        }
        this.gradient = new LinearGradient(0.0f, 0.0f, getWidth(), 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = (this.progress / this.max) * 180.0f;
        Paint paint = this.paint;
        Intrinsics.checkNotNull(paint);
        paint.setShader(null);
        Paint paint2 = this.paint;
        Intrinsics.checkNotNull(paint2);
        paint2.setColor(this.trackColor);
        RectF rectF = this.rectF;
        Paint paint3 = this.paint;
        Intrinsics.checkNotNull(paint3);
        canvas.drawArc(rectF, 180.0f, 180.0f, false, paint3);
        Paint paint4 = this.paint;
        Intrinsics.checkNotNull(paint4);
        paint4.setShader(this.gradient);
        Paint paint5 = this.paint;
        Intrinsics.checkNotNull(paint5);
        paint5.setColor(this.progressColor);
        RectF rectF2 = this.rectF;
        Paint paint6 = this.paint;
        Intrinsics.checkNotNull(paint6);
        canvas.drawArc(rectF2, 180.0f, f, false, paint6);
    }
}
