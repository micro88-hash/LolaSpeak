package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: RoundedCompositeDrawable.kt */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rB5\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\u000fJ\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0014J\u0018\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020 H\u0002J \u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020 H\u0002J\u0010\u0010/\u001a\u00020&2\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020 H\u0016J\u0012\u00104\u001a\u00020&2\b\u00105\u001a\u0004\u0018\u000106H\u0016J\b\u00107\u001a\u00020 H\u0016R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/RoundedCompositeDrawable;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "topStartDp", "", "topEndDp", "bottomEndDp", "bottomStartDp", "strokeWidthDp", "borderDrawable", "fillDrawable", "<init>", "(Landroid/content/Context;FFFFFLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "radiusDp", "(Landroid/content/Context;FFLandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "density", "strokeWidthPx", "cornerRadiiPx", "", "uniformRadius", "", "outerRect", "Landroid/graphics/RectF;", "innerRect", "borderPaint", "Landroid/graphics/Paint;", "fillPaint", "borderPath", "Landroid/graphics/Path;", "fillPath", "lastWidth", "", "lastHeight", "borderShaderCache", "Landroid/graphics/BitmapShader;", "fillShaderCache", "onBoundsChange", "", "bounds", "Landroid/graphics/Rect;", "updateShaders", "width", "height", "createOptimizedBitmap", "Landroid/graphics/Bitmap;", "drawable", "draw", "canvas", "Landroid/graphics/Canvas;", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "getOpacity", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RoundedCompositeDrawable extends Drawable {
    private final Drawable borderDrawable;
    private final Paint borderPaint;
    private final Path borderPath;
    private BitmapShader borderShaderCache;
    private final float[] cornerRadiiPx;
    private final float density;
    private final Drawable fillDrawable;
    private final Paint fillPaint;
    private final Path fillPath;
    private BitmapShader fillShaderCache;
    private final RectF innerRect;
    private int lastHeight;
    private int lastWidth;
    private final RectF outerRect;
    private final float strokeWidthDp;
    private final float strokeWidthPx;
    private final boolean uniformRadius;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public RoundedCompositeDrawable(Context context, float f, float f2, float f3, float f4, float f5, Drawable drawable, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.strokeWidthDp = f5;
        this.borderDrawable = drawable;
        this.fillDrawable = drawable2;
        float f6 = context.getResources().getDisplayMetrics().density;
        this.density = f6;
        this.strokeWidthPx = f5 * f6;
        float[] fArr = new float[8];
        this.cornerRadiiPx = fArr;
        Resources resources = context.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        boolean z = false;
        if (ResourcesExtKt.isRtl(resources)) {
            fArr[0] = f2 * f6;
            fArr[1] = f2 * f6;
            fArr[2] = f * f6;
            fArr[3] = f * f6;
            fArr[4] = f4 * f6;
            fArr[5] = f4 * f6;
            fArr[6] = f3 * f6;
            fArr[7] = f3 * f6;
        } else {
            fArr[0] = f * f6;
            fArr[1] = f * f6;
            fArr[2] = f2 * f6;
            fArr[3] = f2 * f6;
            fArr[4] = f3 * f6;
            fArr[5] = f3 * f6;
            fArr[6] = f4 * f6;
            fArr[7] = f4 * f6;
        }
        float f7 = fArr[0];
        int length = fArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            } else if (fArr[i] != f7) {
                break;
            } else {
                i++;
            }
        }
        this.uniformRadius = z;
        this.outerRect = new RectF();
        this.innerRect = new RectF();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.borderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        this.fillPaint = paint2;
        this.borderPath = new Path();
        this.fillPath = new Path();
        this.lastWidth = -1;
        this.lastHeight = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedCompositeDrawable(Context context, float f, float f2, Drawable drawable, Drawable drawable2) {
        this(context, f, f, f, f, f2, drawable, drawable2);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        int width = bounds.width();
        int height = bounds.height();
        if (width <= 0 || height <= 0) {
            return;
        }
        boolean z = (width == this.lastWidth && height == this.lastHeight) ? false : true;
        this.outerRect.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
        this.innerRect.set(bounds.left + this.strokeWidthPx, bounds.top + this.strokeWidthPx, bounds.right - this.strokeWidthPx, bounds.bottom - this.strokeWidthPx);
        if (z) {
            this.borderPath.reset();
            this.borderPath.setFillType(Path.FillType.EVEN_ODD);
            this.fillPath.reset();
            if (this.uniformRadius) {
                float f = this.cornerRadiiPx[0];
                float coerceAtLeast = RangesKt.coerceAtLeast(f - this.strokeWidthPx, 0.0f);
                this.borderPath.addRoundRect(this.outerRect, f, f, Path.Direction.CW);
                this.borderPath.addRoundRect(this.innerRect, coerceAtLeast, coerceAtLeast, Path.Direction.CW);
                this.fillPath.addRoundRect(this.outerRect, f, f, Path.Direction.CW);
            } else {
                float[] fArr = new float[8];
                for (int i = 0; i < 8; i++) {
                    fArr[i] = RangesKt.coerceAtLeast(this.cornerRadiiPx[i] - this.strokeWidthPx, 0.0f);
                }
                this.borderPath.addRoundRect(this.outerRect, this.cornerRadiiPx, Path.Direction.CW);
                this.borderPath.addRoundRect(this.innerRect, fArr, Path.Direction.CW);
                this.fillPath.addRoundRect(this.outerRect, this.cornerRadiiPx, Path.Direction.CW);
            }
            updateShaders(width, height);
            this.lastWidth = width;
            this.lastHeight = height;
        }
    }

    private final void updateShaders(int width, int height) {
        Drawable drawable = this.borderDrawable;
        if (drawable != null) {
            this.borderShaderCache = new BitmapShader(createOptimizedBitmap(drawable, width, height), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            float width2 = width / r0.getWidth();
            float height2 = height / r0.getHeight();
            if (width2 != 1.0f || height2 != 1.0f) {
                Matrix matrix = new Matrix();
                matrix.setScale(width2, height2);
                BitmapShader bitmapShader = this.borderShaderCache;
                if (bitmapShader != null) {
                    bitmapShader.setLocalMatrix(matrix);
                }
            }
            this.borderPaint.setShader(this.borderShaderCache);
        } else {
            this.borderPaint.setShader(null);
            this.borderShaderCache = null;
        }
        Drawable drawable2 = this.fillDrawable;
        if (drawable2 != null) {
            this.fillShaderCache = new BitmapShader(createOptimizedBitmap(drawable2, width, height), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            float width3 = width / r0.getWidth();
            float height3 = height / r0.getHeight();
            if (width3 != 1.0f || height3 != 1.0f) {
                Matrix matrix2 = new Matrix();
                matrix2.setScale(width3, height3);
                BitmapShader bitmapShader2 = this.fillShaderCache;
                if (bitmapShader2 != null) {
                    bitmapShader2.setLocalMatrix(matrix2);
                }
            }
            this.fillPaint.setShader(this.fillShaderCache);
            return;
        }
        this.fillPaint.setShader(null);
        this.fillShaderCache = null;
    }

    private final Bitmap createOptimizedBitmap(Drawable drawable, int width, int height) {
        int i;
        int i2 = 256;
        if (width <= 256 && height <= 256) {
            return DrawableKt.toBitmap(drawable, width, height, Bitmap.Config.ARGB_8888);
        }
        float f = width / height;
        if (f > 1.0f) {
            i = (int) (256 / f);
        } else {
            int i3 = (int) (256 * f);
            i = 256;
            i2 = i3;
        }
        return DrawableKt.toBitmap(drawable, i2, i, Bitmap.Config.ARGB_8888);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.innerRect.isEmpty() && this.fillDrawable != null) {
            canvas.drawPath(this.fillPath, this.fillPaint);
        }
        if (this.outerRect.isEmpty() || this.borderDrawable == null) {
            return;
        }
        canvas.drawPath(this.borderPath, this.borderPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.borderPaint.setAlpha(alpha);
        this.fillPaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.borderPaint.setColorFilter(colorFilter);
        this.fillPaint.setColorFilter(colorFilter);
    }
}
