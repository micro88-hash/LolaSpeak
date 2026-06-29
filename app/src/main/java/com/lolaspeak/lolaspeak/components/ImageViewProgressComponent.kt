package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.flexbox.FlexboxLayout;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageViewProgressComponent.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\u0015\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/ImageViewProgressComponent;", "Lcom/google/android/flexbox/FlexboxLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "total", "completed", "imageViews", "", "Landroid/widget/ImageView;", "imageSize", "imageMargin", "filledDrawableRes", "emptyDrawableRes", "setData", "", "updateViews", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ImageViewProgressComponent extends FlexboxLayout {
    private int completed;
    private int emptyDrawableRes;
    private int filledDrawableRes;
    private int imageMargin;
    private int imageSize;
    private final List<ImageView> imageViews;
    private int total;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageViewProgressComponent(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageViewProgressComponent(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewProgressComponent(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.imageViews = new ArrayList();
        this.imageSize = UIHelper.dip2px(context, 24.0f);
        this.imageMargin = UIHelper.dip2px(context, 8.0f);
        this.filledDrawableRes = R.drawable.ic_star_24_yellow;
        this.emptyDrawableRes = R.drawable.ic_star_24_border;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ImageViewProgressComponent, 0, 0);
        try {
            this.imageSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageSize, this.imageSize);
            this.imageMargin = obtainStyledAttributes.getDimensionPixelSize(R.styleable.ImageViewProgressComponent_imageMargin, this.imageMargin);
            this.filledDrawableRes = obtainStyledAttributes.getResourceId(R.styleable.ImageViewProgressComponent_filledDrawable, this.filledDrawableRes);
            this.emptyDrawableRes = obtainStyledAttributes.getResourceId(R.styleable.ImageViewProgressComponent_emptyDrawable, this.emptyDrawableRes);
            this.total = obtainStyledAttributes.getInt(R.styleable.ImageViewProgressComponent_total, this.total);
            this.completed = obtainStyledAttributes.getInt(R.styleable.ImageViewProgressComponent_completed, this.completed);
            obtainStyledAttributes.recycle();
            setFlexWrap(1);
            setJustifyContent(2);
            updateViews();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public /* synthetic */ ImageViewProgressComponent(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setData(int total, int completed) {
        this.total = total;
        this.completed = completed;
        updateViews();
    }

    private final void updateViews() {
        removeAllViews();
        this.imageViews.clear();
        int i = this.total;
        int i2 = 0;
        while (i2 < i) {
            ImageView imageView = new ImageView(getContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int i3 = this.imageSize;
            FlexboxLayout.LayoutParams layoutParams = new FlexboxLayout.LayoutParams(i3, i3);
            int i4 = this.imageMargin;
            layoutParams.setMargins(i4, i4, i4, i4);
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(i2 < this.completed ? this.filledDrawableRes : this.emptyDrawableRes);
            this.imageViews.add(imageView);
            addView(imageView);
            i2++;
        }
    }
}
