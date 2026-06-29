package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.lolaspeak.lolaspeak.R;
import io.sentry.Session;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* compiled from: AdaptiveTextView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0002J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J(\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0014J\u001c\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/AdaptiveTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isTextAdjusted", "", "minTextSize", "", "adjustTextSize", "", "findLongestWord", "", "onSizeChanged", "w", "h", "oldw", "oldh", "setText", "text", "", "type", "Landroid/widget/TextView$BufferType;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdaptiveTextView extends AppCompatTextView {
    private boolean isTextAdjusted;
    private float minTextSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptiveTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.minTextSize = 8.0f;
        int[] AdaptiveTextView = R.styleable.AdaptiveTextView;
        Intrinsics.checkNotNullExpressionValue(AdaptiveTextView, "AdaptiveTextView");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AdaptiveTextView, i, 0);
        this.minTextSize = obtainStyledAttributes.getDimension(R.styleable.AdaptiveTextView_minTextSize, 8.0f);
        obtainStyledAttributes.recycle();
    }

    public /* synthetic */ AdaptiveTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void adjustTextSize() {
        if (this.isTextAdjusted) {
            return;
        }
        post(new Runnable() { // from class: com.lolaspeak.lolaspeak.components.AdaptiveTextView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AdaptiveTextView.adjustTextSize$lambda$0(AdaptiveTextView.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void adjustTextSize$lambda$0(AdaptiveTextView adaptiveTextView) {
        int measuredWidth = (adaptiveTextView.getMeasuredWidth() - adaptiveTextView.getPaddingLeft()) - adaptiveTextView.getPaddingRight();
        String findLongestWord = adaptiveTextView.findLongestWord();
        if (findLongestWord != null) {
            float f = measuredWidth;
            if (adaptiveTextView.getPaint().measureText(findLongestWord) > f) {
                float textSize = adaptiveTextView.getTextSize();
                float f2 = adaptiveTextView.minTextSize;
                while (adaptiveTextView.getPaint().measureText(findLongestWord) > f && textSize > f2) {
                    textSize -= 1.0f;
                    adaptiveTextView.setTextSize(0, textSize);
                    if (textSize <= f2) {
                        break;
                    }
                }
                adaptiveTextView.isTextAdjusted = true;
            }
        }
    }

    private final String findLongestWord() {
        Object obj;
        Iterator<T> it = new Regex("\\s+").split(getText().toString(), 0).iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int length = ((String) next).length();
                do {
                    Object next2 = it.next();
                    int length2 = ((String) next2).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (String) obj;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        adjustTextSize();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        this.isTextAdjusted = false;
        adjustTextSize();
    }
}
