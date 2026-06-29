package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.drawable.DrawableKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.R;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GradientBorderView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011J(\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0014J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u001dH\u0014R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/GradientBorderView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "borderPaint", "Landroid/graphics/Paint;", "cornerRadius", "", "rect", "Landroid/graphics/RectF;", "shaderDrawable", "Landroid/graphics/drawable/Drawable;", "setBorderDrawable", "", "drawable", "onSizeChanged", "w", "h", "oldw", "oldh", "updateBorderPaint", "onDraw", "canvas", "Landroid/graphics/Canvas;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GradientBorderView extends View {
    private final Paint borderPaint;
    private float cornerRadius;
    private final RectF rect;
    private Drawable shaderDrawable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientBorderView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GradientBorderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GradientBorderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.borderPaint = paint;
        this.rect = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        if (attributeSet != null) {
            int[] GradientBorderView = R.styleable.GradientBorderView;
            Intrinsics.checkNotNullExpressionValue(GradientBorderView, "GradientBorderView");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, GradientBorderView, i, 0);
            this.shaderDrawable = obtainStyledAttributes.getDrawable(R.styleable.GradientBorderView_gradientBitmap);
            float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.GradientBorderView_strokeWidth, 4);
            this.cornerRadius = obtainStyledAttributes.getDimension(R.styleable.GradientBorderView_cornerRadius, 16.0f);
            paint.setStrokeWidth(dimensionPixelSize);
            obtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ GradientBorderView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setBorderDrawable(Drawable drawable) {
        this.shaderDrawable = drawable;
        updateBorderPaint(getWidth(), getHeight());
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        updateBorderPaint(w, h);
    }

    private final void updateBorderPaint(int w, int h) {
        if (this.shaderDrawable == null || w <= 0 || h <= 0) {
            return;
        }
        this.rect.set(this.borderPaint.getStrokeWidth() / 2.0f, this.borderPaint.getStrokeWidth() / 2.0f, w - (this.borderPaint.getStrokeWidth() / 2.0f), h - (this.borderPaint.getStrokeWidth() / 2.0f));
        Drawable drawable = this.shaderDrawable;
        Intrinsics.checkNotNull(drawable);
        this.borderPaint.setShader(new BitmapShader(DrawableKt.toBitmap$default(drawable, w, h, null, 4, null), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRoundRect(this.rect, this.cornerRadius - (this.borderPaint.getStrokeWidth() / 2.0f), this.cornerRadius - (this.borderPaint.getStrokeWidth() / 2.0f), this.borderPaint);
    }
}
