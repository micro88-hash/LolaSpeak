package com.lolaspeak.lolaspeak.components;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ShimmerLayout.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001IB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\tH\u0016J\u0010\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u000fH\u0016J\u0010\u0010&\u001a\u00020\"2\u0006\u0010#\u001a\u00020\tH\u0014J\u0012\u0010'\u001a\u00020(2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010)\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\b\u0010,\u001a\u00020(H\u0014J\u0006\u0010-\u001a\u00020\"J\u0006\u0010.\u001a\u00020\"J\b\u0010/\u001a\u00020\"H\u0014J\b\u00100\u001a\u00020\"H\u0014J\u0010\u00101\u001a\u00020\"2\u0006\u00102\u001a\u000203H\u0016J\u0010\u00104\u001a\u00020\"2\u0006\u00102\u001a\u000203H\u0016J0\u00105\u001a\u00020\"2\u0006\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0014J\b\u0010:\u001a\u00020\"H\u0002J(\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\t2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0014J\u0010\u0010@\u001a\u00020\"2\u0006\u0010A\u001a\u00020BH\u0014J+\u0010C\u001a\u00020\"2\u0012\u0010D\u001a\n\u0012\u0006\b\u0001\u0012\u0002030E\"\u0002032\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010GJ\u0006\u0010H\u001a\u00020\"R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ShimmerLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "baseColor", "", "highlightAlpha", "", "speed", "tiltDeg", "autoStart", "", "basePaint", "Landroid/graphics/Paint;", "maskShapePaint", "shimmerPaint", "gradient", "Landroid/graphics/LinearGradient;", "matrix", "Landroid/graphics/Matrix;", "animator", "Landroid/animation/ValueAnimator;", "waveOffset", "gradientSpread", "maskPath", "Landroid/graphics/Path;", "r", "Landroid/graphics/RectF;", "needsRebuild", "setVisibility", "", "visibility", "onVisibilityAggregated", "isVisible", "onWindowVisibilityChanged", "generateLayoutParams", "Lcom/lolaspeak/lolaspeak/components/ShimmerLayout$LayoutParams;", "checkLayoutParams", "p", "Landroid/view/ViewGroup$LayoutParams;", "generateDefaultLayoutParams", "startShimmer", "stopShimmer", "onAttachedToWindow", "onDetachedFromWindow", "onViewAdded", "child", "Landroid/view/View;", "onViewRemoved", "onLayout", "changed", "l", "t", "b", "rebuildMaskPath", "onSizeChanged", "w", "h", "oldw", "oldh", "dispatchDraw", "canvas", "Landroid/graphics/Canvas;", "setPlaceholders", "views", "", "cornerDp", "([Landroid/view/View;Ljava/lang/Float;)V", "clearPlaceholders", "LayoutParams", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ShimmerLayout extends ConstraintLayout {
    private ValueAnimator animator;
    private boolean autoStart;
    private int baseColor;
    private final Paint basePaint;
    private LinearGradient gradient;
    private float gradientSpread;
    private float highlightAlpha;
    private final Path maskPath;
    private final Paint maskShapePaint;
    private final Matrix matrix;
    private boolean needsRebuild;
    private float offset;
    private final RectF r;
    private final Paint shimmerPaint;
    private float speed;
    private float tiltDeg;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ShimmerLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShimmerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.baseColor = -1;
        this.highlightAlpha = 0.6f;
        this.speed = 1.0f;
        this.tiltDeg = 12.0f;
        Paint paint = new Paint(1);
        paint.setColor(this.baseColor);
        this.basePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(-1);
        this.maskShapePaint = paint2;
        this.shimmerPaint = new Paint(1);
        this.matrix = new Matrix();
        this.maskPath = new Path();
        this.r = new RectF();
        this.needsRebuild = true;
        setWillNotDraw(false);
        int[] ShimmerLayout = R.styleable.ShimmerLayout;
        Intrinsics.checkNotNullExpressionValue(ShimmerLayout, "ShimmerLayout");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ShimmerLayout, 0, 0);
        this.baseColor = obtainStyledAttributes.getColor(R.styleable.ShimmerLayout_shimmer_baseColor, this.baseColor);
        this.highlightAlpha = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_highlightAlpha, this.highlightAlpha);
        this.speed = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_speed, this.speed);
        this.tiltDeg = obtainStyledAttributes.getFloat(R.styleable.ShimmerLayout_shimmer_tiltDegrees, this.tiltDeg);
        this.autoStart = obtainStyledAttributes.getBoolean(R.styleable.ShimmerLayout_shimmer_autoStart, this.autoStart);
        obtainStyledAttributes.recycle();
        paint.setColor(this.baseColor);
        if (this.autoStart) {
            post(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.ShimmerLayout$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ShimmerLayout.this.startShimmer();
                }
            });
        }
    }

    public /* synthetic */ ShimmerLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        int visibility2 = getVisibility();
        super.setVisibility(visibility);
        if (visibility2 != visibility) {
            if (visibility == 0) {
                startShimmer();
            } else {
                stopShimmer();
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean isVisible) {
        super.onVisibilityAggregated(isVisible);
        if (isVisible) {
            startShimmer();
        } else {
            stopShimmer();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int visibility) {
        super.onWindowVisibilityChanged(visibility);
        if (visibility == 0) {
            startShimmer();
        } else {
            stopShimmer();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new LayoutParams(context, attrs);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* compiled from: ShimmerLayout.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0006\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0006\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ShimmerLayout$LayoutParams;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "c", "Landroid/content/Context;", "a", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "w", "", "h", "(II)V", "source", "Landroid/view/ViewGroup$LayoutParams;", "(Landroid/view/ViewGroup$LayoutParams;)V", "isPlaceholder", "", "()Z", "setPlaceholder", "(Z)V", "cornerRadiusPx", "", "getCornerRadiusPx", "()F", "setCornerRadiusPx", "(F)V", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LayoutParams extends ConstraintLayout.LayoutParams {
        private float cornerRadiusPx;
        private boolean isPlaceholder;

        /* renamed from: isPlaceholder, reason: from getter */
        public final boolean getIsPlaceholder() {
            return this.isPlaceholder;
        }

        public final void setPlaceholder(boolean z) {
            this.isPlaceholder = z;
        }

        public final float getCornerRadiusPx() {
            return this.cornerRadiusPx;
        }

        public final void setCornerRadiusPx(float f) {
            this.cornerRadiusPx = f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(Context c, AttributeSet attributeSet) {
            super(c, attributeSet);
            Intrinsics.checkNotNullParameter(c, "c");
            this.cornerRadiusPx = 16.0f;
            int[] ShimmerLayout_Layout = R.styleable.ShimmerLayout_Layout;
            Intrinsics.checkNotNullExpressionValue(ShimmerLayout_Layout, "ShimmerLayout_Layout");
            TypedArray obtainStyledAttributes = c.obtainStyledAttributes(attributeSet, ShimmerLayout_Layout, 0, 0);
            this.isPlaceholder = obtainStyledAttributes.getBoolean(R.styleable.ShimmerLayout_Layout_shimmer_placeholder, false);
            this.cornerRadiusPx = obtainStyledAttributes.getDimension(R.styleable.ShimmerLayout_Layout_shimmer_cornerRadius, c.getResources().getDisplayMetrics().density * 16.0f);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.cornerRadiusPx = 16.0f;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            this.cornerRadiusPx = 16.0f;
        }
    }

    public final void startShimmer() {
        if (this.animator != null || getWidth() == 0) {
            return;
        }
        float width = getWidth();
        float f = this.gradientSpread;
        float f2 = -f;
        this.offset = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, width + f);
        ofFloat.setDuration((long) (1400.0f / RangesKt.coerceAtLeast(this.speed, 0.1f)));
        ofFloat.setRepeatCount(-1);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.components.ShimmerLayout$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ShimmerLayout.startShimmer$lambda$0$0(ShimmerLayout.this, valueAnimator);
            }
        });
        ofFloat.start();
        this.animator = ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startShimmer$lambda$0$0(ShimmerLayout shimmerLayout, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        shimmerLayout.offset = ((Float) animatedValue).floatValue();
        shimmerLayout.invalidate();
    }

    public final void stopShimmer() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.animator = null;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.autoStart) {
            startShimmer();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopShimmer();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onViewAdded(child);
        this.needsRebuild = true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        super.onViewRemoved(child);
        this.needsRebuild = true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        if (changed) {
            this.needsRebuild = true;
        }
    }

    private final void rebuildMaskPath() {
        this.maskPath.reset();
        this.maskPath.setFillType(Path.FillType.WINDING);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? (LayoutParams) layoutParams : null;
            if (layoutParams2 != null && layoutParams2.getIsPlaceholder() && childAt.getVisibility() == 0) {
                this.r.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                this.maskPath.addRoundRect(this.r, layoutParams2.getCornerRadiusPx(), layoutParams2.getCornerRadiusPx(), Path.Direction.CW);
            }
        }
        this.needsRebuild = false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        this.gradientSpread = ((float) Math.hypot(w, h)) * 0.45f;
        int argb = Color.argb((int) (255 * this.highlightAlpha), 255, 255, 255);
        float f = this.gradientSpread;
        LinearGradient linearGradient = new LinearGradient(-f, 0.0f, f, 0.0f, new int[]{0, argb, 0}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.gradient = linearGradient;
        this.shimmerPaint.setShader(linearGradient);
        if (w > 0 && getVisibility() == 0 && this.animator == null) {
            startShimmer();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.needsRebuild) {
            rebuildMaskPath();
        }
        super.dispatchDraw(canvas);
        if (this.maskPath.isEmpty()) {
            return;
        }
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? (LayoutParams) layoutParams : null;
            if (layoutParams2 != null && layoutParams2.getIsPlaceholder() && childAt.getVisibility() == 0) {
                this.r.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                canvas.drawRoundRect(this.r, layoutParams2.getCornerRadiusPx(), layoutParams2.getCornerRadiusPx(), this.basePaint);
            }
            i++;
        }
        if (this.animator == null) {
            return;
        }
        float width = getWidth();
        float height = getHeight();
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, width, height, null);
        canvas.drawPath(this.maskPath, this.maskShapePaint);
        this.matrix.reset();
        this.matrix.setRotate(this.tiltDeg, width / 2.0f, height / 2.0f);
        this.matrix.postTranslate(this.offset, 0.0f);
        LinearGradient linearGradient = this.gradient;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(this.matrix);
        }
        this.shimmerPaint.setBlendMode(BlendMode.SRC_IN);
        canvas.drawRect(0.0f, 0.0f, width, height, this.shimmerPaint);
        this.shimmerPaint.setBlendMode(null);
        canvas.restoreToCount(saveLayer);
    }

    public static /* synthetic */ void setPlaceholders$default(ShimmerLayout shimmerLayout, View[] viewArr, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        shimmerLayout.setPlaceholders(viewArr, f);
    }

    public final void setPlaceholders(View[] views, Float cornerDp) {
        Intrinsics.checkNotNullParameter(views, "views");
        Float valueOf = cornerDp != null ? Float.valueOf(cornerDp.floatValue() * getResources().getDisplayMetrics().density) : null;
        for (View view : views) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                layoutParams2.setPlaceholder(true);
                if (valueOf != null) {
                    layoutParams2.setCornerRadiusPx(valueOf.floatValue());
                }
            }
        }
        this.needsRebuild = true;
        invalidate();
    }

    public final void clearPlaceholders() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i).getLayoutParams();
            if (layoutParams instanceof LayoutParams) {
                ((LayoutParams) layoutParams).setPlaceholder(false);
            }
        }
        this.needsRebuild = true;
        invalidate();
    }
}
