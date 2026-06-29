package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashedCircularProgressView.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001>B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0007J\u0016\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007J\u001a\u0010*\u001a\u00020%2\b\b\u0001\u0010+\u001a\u00020\u00072\b\b\u0001\u0010,\u001a\u00020\u0007J\u0016\u0010-\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007J\u001a\u0010.\u001a\u00020%2\b\b\u0001\u0010+\u001a\u00020\u00072\b\b\u0001\u0010,\u001a\u00020\u0007J(\u00105\u001a\u00020%2\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00072\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\u0007H\u0014J\b\u0010:\u001a\u00020%H\u0002J\u0010\u0010;\u001a\u00020%2\u0006\u0010<\u001a\u00020=H\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010!\u001a\u00020\u000f8BX\u0082\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R$\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u0006?"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/DashedCircularProgressView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "arcPaint", "Landroid/graphics/Paint;", "gradientPositions", "", "centerX", "", "centerY", "radius", "dashLength", "progressDashWidth", "bgDashWidth", "dashCount", "angularOffset", "progressGradientColors", "", "bgGradientColors", "dashPathEffect", "Landroid/graphics/PathEffect;", "progressGradient", "Landroid/graphics/LinearGradient;", "bgGradient", "topElement", "Lcom/lolaspeak/lolaspeak/components/DashedCircularProgressView$TopElement;", "gapLength", "getGapLength", "()F", "setDashCount", "", "count", "setBgGradientColors", "startColor", "endColor", "setBgGradientColorsRes", "startColorRes", "endColorRes", "setProgressGradientColors", "setProgressGradientColorsRes", "value", "progress", "getProgress", "()I", "setProgress", "(I)V", "onSizeChanged", "w", "h", "oldw", "oldh", "calculateGeometry", "onDraw", "canvas", "Landroid/graphics/Canvas;", "TopElement", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DashedCircularProgressView extends View {
    private float angularOffset;
    private final Paint arcPaint;
    private float bgDashWidth;
    private LinearGradient bgGradient;
    private int[] bgGradientColors;
    private float centerX;
    private float centerY;
    private int dashCount;
    private float dashLength;
    private PathEffect dashPathEffect;
    private float gapLength;
    private final float[] gradientPositions;
    private int progress;
    private float progressDashWidth;
    private LinearGradient progressGradient;
    private int[] progressGradientColors;
    private float radius;
    private TopElement topElement;

    /* compiled from: DashedCircularProgressView.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TopElement.values().length];
            try {
                iArr[TopElement.DASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TopElement.GAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DashedCircularProgressView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DashedCircularProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DashedCircularProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.arcPaint = paint;
        this.gradientPositions = new float[]{0.0f, 1.0f};
        this.dashLength = 20.0f;
        this.progressDashWidth = 20.0f;
        this.bgDashWidth = 20.0f;
        this.dashCount = 10;
        this.topElement = TopElement.DASH;
        this.gapLength = 10.0f;
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        setScaleX(ResourcesExtKt.getLayoutDirectionSign(r1));
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.DashedCircularProgressView);
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        int i2 = R.styleable.DashedCircularProgressView_topElement;
        TopElement topElement = TopElement.DASH;
        int i3 = obtainStyledAttributes.getInt(i2, -1);
        this.topElement = i3 >= 0 ? TopElement.values()[i3] : topElement;
        this.gapLength = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DashedCircularProgressView_gapLength, 10);
        this.progressDashWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DashedCircularProgressView_progressDashWidth, 20);
        this.bgDashWidth = obtainStyledAttributes.getDimensionPixelSize(R.styleable.DashedCircularProgressView_bgDashWidth, 20);
        this.dashCount = obtainStyledAttributes.getInt(R.styleable.DashedCircularProgressView_dashCount, 10);
        this.progressGradientColors = new int[]{obtainStyledAttributes.getColor(R.styleable.DashedCircularProgressView_progressGradientStartColor, context.getColor(R.color.text_label07)), obtainStyledAttributes.getColor(R.styleable.DashedCircularProgressView_progressGradientEndColor, context.getColor(R.color.text_label07))};
        this.bgGradientColors = new int[]{obtainStyledAttributes.getColor(R.styleable.DashedCircularProgressView_bgGradientStartColor, -13353120), obtainStyledAttributes.getColor(R.styleable.DashedCircularProgressView_bgGradientEndColor, -14264480)};
        obtainStyledAttributes.recycle();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.bgDashWidth);
        paint.setColor(-16776961);
    }

    public /* synthetic */ DashedCircularProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final float getGapLength() {
        if (this.dashCount == 1) {
            return 0.0f;
        }
        return this.gapLength;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DashedCircularProgressView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/DashedCircularProgressView$TopElement;", "", "<init>", "(Ljava/lang/String;I)V", "DASH", "GAP", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class TopElement {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TopElement[] $VALUES;
        public static final TopElement DASH = new TopElement("DASH", 0);
        public static final TopElement GAP = new TopElement("GAP", 1);

        private static final /* synthetic */ TopElement[] $values() {
            return new TopElement[]{DASH, GAP};
        }

        public static EnumEntries<TopElement> getEntries() {
            return $ENTRIES;
        }

        public static TopElement valueOf(String str) {
            return (TopElement) Enum.valueOf(TopElement.class, str);
        }

        public static TopElement[] values() {
            return (TopElement[]) $VALUES.clone();
        }

        private TopElement(String str, int i) {
        }

        static {
            TopElement[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    public final void setDashCount(int count) {
        if (count > 0) {
            this.dashCount = count;
        }
        calculateGeometry();
        invalidate();
    }

    public final void setBgGradientColors(int startColor, int endColor) {
        int[] iArr = this.bgGradientColors;
        iArr[0] = startColor;
        iArr[1] = endColor;
        calculateGeometry();
        invalidate();
    }

    public final void setBgGradientColorsRes(int startColorRes, int endColorRes) {
        this.bgGradientColors[0] = getContext().getColor(startColorRes);
        this.bgGradientColors[1] = getContext().getColor(endColorRes);
        calculateGeometry();
        invalidate();
    }

    public final void setProgressGradientColors(int startColor, int endColor) {
        int[] iArr = this.progressGradientColors;
        iArr[0] = startColor;
        iArr[1] = endColor;
        calculateGeometry();
        invalidate();
    }

    public final void setProgressGradientColorsRes(int startColorRes, int endColorRes) {
        this.progressGradientColors[0] = getContext().getColor(startColorRes);
        this.progressGradientColors[1] = getContext().getColor(endColorRes);
        calculateGeometry();
        invalidate();
    }

    public final int getProgress() {
        return this.progress;
    }

    public final void setProgress(int i) {
        this.progress = Math.max(i, 0);
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        calculateGeometry();
    }

    private final void calculateGeometry() {
        float f;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        this.centerX = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        this.centerY = height;
        float min = Math.min(this.centerX, height) - (Math.max(this.progressDashWidth, this.bgDashWidth) / 2.0f);
        this.radius = min;
        this.dashLength = (float) (((min * 6.283185307179586d) / this.dashCount) - getGapLength());
        this.dashPathEffect = new DashPathEffect(new float[]{this.dashLength, getGapLength()}, 0.0f);
        float f2 = this.centerX;
        float f3 = this.radius;
        float f4 = this.centerY;
        this.progressGradient = new LinearGradient(f2 - f3, f4, f2 + f3, f4, this.progressGradientColors, this.gradientPositions, Shader.TileMode.CLAMP);
        float f5 = this.centerX;
        float f6 = this.radius;
        float f7 = this.centerY;
        this.bgGradient = new LinearGradient(f5 - f6, f7, f5 + f6, f7, this.bgGradientColors, this.gradientPositions, Shader.TileMode.CLAMP);
        int i = WhenMappings.$EnumSwitchMapping$0[this.topElement.ordinal()];
        if (i == 1) {
            f = (-90.0f) - ((float) ((360.0f / (this.radius * 6.283185307179586d)) * (this.dashLength / 2)));
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = ((float) ((360.0f / (this.radius * 6.283185307179586d)) * (getGapLength() / 2))) - 90.0f;
        }
        this.angularOffset = f;
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        setRotation(f * ResourcesExtKt.getLayoutDirectionSign(r1));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint paint = this.arcPaint;
        PathEffect pathEffect = this.dashPathEffect;
        LinearGradient linearGradient = null;
        if (pathEffect == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dashPathEffect");
            pathEffect = null;
        }
        paint.setPathEffect(pathEffect);
        Paint paint2 = this.arcPaint;
        LinearGradient linearGradient2 = this.bgGradient;
        if (linearGradient2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgGradient");
            linearGradient2 = null;
        }
        paint2.setShader(linearGradient2);
        this.arcPaint.setStrokeWidth(this.bgDashWidth);
        float f = this.centerX;
        float f2 = this.radius;
        float f3 = this.centerY;
        canvas.drawArc(f - f2, f3 - f2, f + f2, f2 + f3, 0.0f, 360.0f, false, this.arcPaint);
        Paint paint3 = this.arcPaint;
        LinearGradient linearGradient3 = this.progressGradient;
        if (linearGradient3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressGradient");
        } else {
            linearGradient = linearGradient3;
        }
        paint3.setShader(linearGradient);
        this.arcPaint.setStrokeWidth(this.progressDashWidth);
        int min = Math.min(this.progress, this.dashCount);
        float gapLength = (float) ((360.0f / (this.radius * 6.283185307179586d)) * ((this.dashLength * min) + (getGapLength() * Math.max(min - 1, 0))));
        float f4 = this.centerX;
        float f5 = this.radius;
        float f6 = this.centerY;
        canvas.drawArc(f4 - f5, f6 - f5, f4 + f5, f6 + f5, 0.0f, gapLength, false, this.arcPaint);
    }
}
