package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlphaGradientConstraintLayout.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001#B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0007H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0012H\u0002J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J.\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u000b2\b\b\u0002\u0010!\u001a\u00020\u000b2\b\b\u0002\u0010\"\u001a\u00020\u000bR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/AlphaGradientConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "topGradientSize", "", "bottomGradientSize", "startGradientSize", "endGradientSize", "gradientPaint", "Landroid/graphics/Paint;", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "parseGradientSize", "typedArray", "Landroid/content/res/TypedArray;", "index", "setGradientSizesForInsets", "systemInsets", "Landroidx/core/graphics/Insets;", "updateGradientSizesForInsets", "applyGradients", "setGradientSizes", "top", "bottom", "start", "end", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AlphaGradientConstraintLayout extends ConstraintLayout {
    public static final float SYSTEM_INSET = -1.0f;
    private float bottomGradientSize;
    private float endGradientSize;
    private final Paint gradientPaint;
    private float startGradientSize;
    private float topGradientSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaGradientConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AlphaGradientConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaGradientConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.gradientPaint = paint;
        if (attributeSet != null) {
            int[] AlphaGradientConstraintLayout = R.styleable.AlphaGradientConstraintLayout;
            Intrinsics.checkNotNullExpressionValue(AlphaGradientConstraintLayout, "AlphaGradientConstraintLayout");
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AlphaGradientConstraintLayout, i, 0);
            this.topGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_topGradientSize);
            this.bottomGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_bottomGradientSize);
            this.startGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_startGradientSize);
            this.endGradientSize = parseGradientSize(obtainStyledAttributes, R.styleable.AlphaGradientConstraintLayout_endGradientSize);
            obtainStyledAttributes.recycle();
        }
        setLayerType(2, null);
        if (!isInEditMode()) {
            setGradientSizesForInsets(ContextExtKt.getSystemInsets(context));
        }
        updateGradientSizesForInsets();
    }

    public /* synthetic */ AlphaGradientConstraintLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null);
        super.dispatchDraw(canvas);
        applyGradients(canvas);
        canvas.restoreToCount(saveLayer);
    }

    private final float parseGradientSize(TypedArray typedArray, int index) {
        TypedValue peekValue = typedArray.peekValue(index);
        if (peekValue == null) {
            return 0.0f;
        }
        int i = peekValue.type;
        if (i != 5) {
            return (i == 16 && typedArray.getInt(index, 0) == -1) ? -1.0f : 0.0f;
        }
        return typedArray.getDimension(index, 0.0f);
    }

    private final void setGradientSizesForInsets(Insets systemInsets) {
        if (this.topGradientSize == -1.0f) {
            this.topGradientSize = systemInsets.top;
        }
        if (this.bottomGradientSize == -1.0f) {
            this.bottomGradientSize = systemInsets.bottom;
        }
        if (this.startGradientSize == -1.0f) {
            this.startGradientSize = systemInsets.left;
        }
        if (this.endGradientSize == -1.0f) {
            this.endGradientSize = systemInsets.right;
        }
    }

    private final void updateGradientSizesForInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.components.AlphaGradientConstraintLayout$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat updateGradientSizesForInsets$lambda$0;
                updateGradientSizesForInsets$lambda$0 = AlphaGradientConstraintLayout.updateGradientSizesForInsets$lambda$0(AlphaGradientConstraintLayout.this, view, windowInsetsCompat);
                return updateGradientSizesForInsets$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat updateGradientSizesForInsets$lambda$0(AlphaGradientConstraintLayout alphaGradientConstraintLayout, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        alphaGradientConstraintLayout.setGradientSizesForInsets(insets2);
        alphaGradientConstraintLayout.invalidate();
        return insets;
    }

    private final void applyGradients(Canvas canvas) {
        float f;
        float f2;
        float width = getWidth();
        float height = getHeight();
        float f3 = this.topGradientSize;
        float f4 = f3 == -1.0f ? 0.0f : f3;
        float f5 = this.bottomGradientSize;
        if (f5 == -1.0f) {
            f5 = 0.0f;
        }
        float f6 = this.startGradientSize;
        if (f6 == -1.0f) {
            f6 = 0.0f;
        }
        float f7 = this.endGradientSize;
        if (f7 == -1.0f) {
            f7 = 0.0f;
        }
        boolean z = getLayoutDirection() == 1;
        float f8 = z ? f7 : f6;
        float f9 = z ? f6 : f7;
        if (f4 > 0.0f) {
            this.gradientPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f4, ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, width, f4, this.gradientPaint);
        }
        if (f5 > 0.0f) {
            float f10 = height - f5;
            f = height;
            this.gradientPaint.setShader(new LinearGradient(0.0f, f10, 0.0f, height, 0, ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, f10, width, f, this.gradientPaint);
        } else {
            f = height;
        }
        if (f8 > 0.0f) {
            this.gradientPaint.setShader(new LinearGradient(0.0f, 0.0f, f8, 0.0f, ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP));
            f2 = f;
            canvas.drawRect(0.0f, 0.0f, f8, f2, this.gradientPaint);
        } else {
            f2 = f;
        }
        if (f9 > 0.0f) {
            float f11 = width - f9;
            this.gradientPaint.setShader(new LinearGradient(f11, 0.0f, width, 0.0f, 0, ViewCompat.MEASURED_STATE_MASK, Shader.TileMode.CLAMP));
            canvas.drawRect(f11, 0.0f, width, f2, this.gradientPaint);
        }
    }

    public static /* synthetic */ void setGradientSizes$default(AlphaGradientConstraintLayout alphaGradientConstraintLayout, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = alphaGradientConstraintLayout.topGradientSize;
        }
        if ((i & 2) != 0) {
            f2 = alphaGradientConstraintLayout.bottomGradientSize;
        }
        if ((i & 4) != 0) {
            f3 = alphaGradientConstraintLayout.startGradientSize;
        }
        if ((i & 8) != 0) {
            f4 = alphaGradientConstraintLayout.endGradientSize;
        }
        alphaGradientConstraintLayout.setGradientSizes(f, f2, f3, f4);
    }

    public final void setGradientSizes(float top, float bottom, float start, float end) {
        this.topGradientSize = top;
        this.bottomGradientSize = bottom;
        this.startGradientSize = start;
        this.endGradientSize = end;
        invalidate();
    }
}
