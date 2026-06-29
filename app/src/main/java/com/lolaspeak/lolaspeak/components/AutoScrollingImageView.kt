package com.lolaspeak.lolaspeak.components;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoScrollingImageView.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0007J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018J\"\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\"\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002J\b\u0010#\u001a\u00020\u0018H\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/AutoScrollingImageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bitmap", "Landroid/graphics/Bitmap;", "firstImage", "Landroid/widget/ImageView;", "secondImage", "duration", "", "bitmapWidth", "", "spacing", "autoPlay", "", "layoutHeight", "setDrawableHeight", "", "height", "setDrawable", "drawable", "Landroid/graphics/drawable/Drawable;", "play", "stop", "startScrolling", "image", "transitionBy", "loopScrolling", "onDetachedFromWindow", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AutoScrollingImageView extends FrameLayout {
    private boolean autoPlay;
    private Bitmap bitmap;
    private float bitmapWidth;
    private long duration;
    private ImageView firstImage;
    private int layoutHeight;
    private ImageView secondImage;
    private int spacing;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoScrollingImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AutoScrollingImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.autoPlay = true;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_height});
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.layoutHeight = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView, i, 0);
            Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes2, "obtainStyledAttributes(...)");
            this.duration = obtainStyledAttributes2.getInt(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_duration, 0);
            this.autoPlay = obtainStyledAttributes2.getBoolean(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_autoPlay, true);
            this.spacing = obtainStyledAttributes2.getDimensionPixelSize(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_spacing, 0);
            Drawable drawable = obtainStyledAttributes2.getDrawable(com.lolaspeak.lolaspeak.R.styleable.AutoScrollingImageView_autoScrollingDrawable);
            if (drawable != null) {
                setDrawable(drawable);
            }
            obtainStyledAttributes2.recycle();
        }
    }

    public /* synthetic */ AutoScrollingImageView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setDrawableHeight(int height) {
        this.layoutHeight = height;
    }

    public final void setDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        int i = this.layoutHeight;
        float intrinsicHeight = i != 0 ? i / drawable.getIntrinsicHeight() : 1.0f;
        float intrinsicWidth = drawable.getIntrinsicWidth() * intrinsicHeight;
        Bitmap bitmap = DrawableKt.toBitmap(drawable, (int) intrinsicWidth, (int) (drawable.getIntrinsicHeight() * intrinsicHeight), null);
        this.bitmap = bitmap;
        this.bitmapWidth = intrinsicWidth;
        if (bitmap != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageBitmap(bitmap);
            imageView.setLayoutParams(new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight()));
            imageView.setTranslationX(this.spacing);
            this.firstImage = imageView;
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setImageBitmap(bitmap);
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(bitmap.getWidth(), bitmap.getHeight()));
            imageView2.setTranslationX(bitmap.getWidth() + (this.spacing * 2));
            this.secondImage = imageView2;
            addView(this.firstImage);
            addView(this.secondImage);
            if (this.autoPlay) {
                play();
            }
        }
    }

    public final void play() {
        float width = this.bitmap != null ? r0.getWidth() : 0.0f;
        startScrolling(this.firstImage, (-width) - this.spacing, this.duration);
        startScrolling(this.secondImage, ((-2) * width) - (this.spacing * 2), 2 * this.duration);
    }

    public final void stop() {
        ViewPropertyAnimator animate;
        ViewPropertyAnimator animate2;
        ImageView imageView = this.firstImage;
        if (imageView != null && (animate2 = imageView.animate()) != null) {
            animate2.cancel();
        }
        ImageView imageView2 = this.secondImage;
        if (imageView2 == null || (animate = imageView2.animate()) == null) {
            return;
        }
        animate.cancel();
    }

    private final void startScrolling(final ImageView image, float transitionBy, long duration) {
        if (image != null) {
            image.animate().translationXBy(transitionBy).setDuration(duration).setInterpolator(new LinearInterpolator()).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.AutoScrollingImageView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AutoScrollingImageView.this.loopScrolling(image);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loopScrolling(final ImageView image) {
        if (image != null) {
            image.setTranslationX(this.bitmapWidth + (this.spacing * 2));
        }
        if (image != null) {
            image.animate().translationXBy(((-2) * this.bitmapWidth) - (this.spacing * 2)).setDuration(2 * this.duration).setInterpolator(new LinearInterpolator()).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.AutoScrollingImageView$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AutoScrollingImageView.this.loopScrolling(image);
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
        ImageView imageView = this.firstImage;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        ImageView imageView2 = this.secondImage;
        if (imageView2 != null) {
            imageView2.setImageBitmap(null);
        }
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.bitmap = null;
    }
}
