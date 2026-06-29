package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WordClickableTextView.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0017B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ \u0010\u0012\u001a\u00020\u00112\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u000fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0007H\u0002R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\"\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/WordClickableTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "lastXClickPosition", "", "Ljava/lang/Float;", "lastYClickPosition", "wordClickListener", "Lkotlin/Function2;", "", "", "setWordClickListener", "listener", "findWordForRightHanded", "Lcom/lolaspeak/lolaspeak/components/WordClickableTextView$ClickResult;", "originalOffset", "ClickResult", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class WordClickableTextView extends AppCompatTextView {
    private Float lastXClickPosition;
    private Float lastYClickPosition;
    private Function2<? super String, ? super Integer, Unit> wordClickListener;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WordClickableTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WordClickableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WordClickableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.components.WordClickableTextView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean _init_$lambda$0;
                _init_$lambda$0 = WordClickableTextView._init_$lambda$0(WordClickableTextView.this, view, motionEvent);
                return _init_$lambda$0;
            }
        });
        setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.components.WordClickableTextView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordClickableTextView._init_$lambda$1(WordClickableTextView.this, view);
            }
        });
    }

    public /* synthetic */ WordClickableTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setWordClickListener(Function2<? super String, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.wordClickListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(WordClickableTextView wordClickableTextView, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                view.performClick();
            }
        } else if (wordClickableTextView.wordClickListener != null) {
            wordClickableTextView.lastXClickPosition = Float.valueOf(motionEvent.getX());
            wordClickableTextView.lastYClickPosition = Float.valueOf(motionEvent.getY());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(WordClickableTextView wordClickableTextView, View view) {
        Function2<? super String, ? super Integer, Unit> function2 = wordClickableTextView.wordClickListener;
        if (function2 != null) {
            ViewExtKt.performHapticFeedback(wordClickableTextView);
            Float f = wordClickableTextView.lastXClickPosition;
            float floatValue = f != null ? f.floatValue() : 0.0f;
            Float f2 = wordClickableTextView.lastYClickPosition;
            ClickResult findWordForRightHanded = wordClickableTextView.findWordForRightHanded(wordClickableTextView.getOffsetForPosition(floatValue, f2 != null ? f2.floatValue() : 0.0f));
            if (findWordForRightHanded.getWord().length() > 0) {
                function2.invoke(findWordForRightHanded.getWord(), Integer.valueOf(findWordForRightHanded.getIndex()));
            }
        }
    }

    private final ClickResult findWordForRightHanded(int originalOffset) {
        if (getText().length() == originalOffset) {
            originalOffset--;
        }
        if (originalOffset > 0) {
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            Character orNull = StringsKt.getOrNull(text, originalOffset);
            if (orNull != null && orNull.charValue() == ' ') {
                originalOffset--;
            }
        }
        int i = originalOffset;
        while (true) {
            try {
                if (getText().charAt(i) != ' ' && getText().charAt(i) != '\n') {
                    i--;
                }
            } catch (StringIndexOutOfBoundsException unused) {
                i = 0;
            }
            while (getText().charAt(originalOffset) != ' ' && getText().charAt(originalOffset) != '\n') {
                try {
                    originalOffset++;
                } catch (StringIndexOutOfBoundsException unused2) {
                    originalOffset = getText().length();
                }
            }
            CharSequence text2 = getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            Character orNull2 = StringsKt.getOrNull(text2, originalOffset - 1);
            if ((orNull2 != null && orNull2.charValue() == ',') || ((orNull2 != null && orNull2.charValue() == '.') || ((orNull2 != null && orNull2.charValue() == '!') || ((orNull2 != null && orNull2.charValue() == '?') || ((orNull2 != null && orNull2.charValue() == ':') || (orNull2 != null && orNull2.charValue() == ';')))))) {
                originalOffset--;
            }
            try {
                CharSequence text3 = getText();
                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                String obj = StringsKt.trim((CharSequence) text3.subSequence(i, originalOffset).toString()).toString();
                CharSequence text4 = getText();
                Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                String obj2 = StringsKt.trim((CharSequence) text4.subSequence(0, i).toString()).toString();
                return new ClickResult(obj, obj2.length() > 0 ? StringsKt.split$default((CharSequence) obj2, new String[]{" "}, false, 0, 6, (Object) null).size() : 0);
            } catch (Exception unused3) {
                return new ClickResult("", -1);
            }
        }
    }

    /* compiled from: WordClickableTextView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/WordClickableTextView$ClickResult;", "", "word", "", "index", "", "<init>", "(Ljava/lang/String;I)V", "getWord", "()Ljava/lang/String;", "getIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class ClickResult {
        private final int index;
        private final String word;

        public static /* synthetic */ ClickResult copy$default(ClickResult clickResult, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = clickResult.word;
            }
            if ((i2 & 2) != 0) {
                i = clickResult.index;
            }
            return clickResult.copy(str, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getWord() {
            return this.word;
        }

        /* renamed from: component2, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        public final ClickResult copy(String word, int index) {
            Intrinsics.checkNotNullParameter(word, "word");
            return new ClickResult(word, index);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClickResult)) {
                return false;
            }
            ClickResult clickResult = (ClickResult) other;
            return Intrinsics.areEqual(this.word, clickResult.word) && this.index == clickResult.index;
        }

        public int hashCode() {
            return (this.word.hashCode() * 31) + Integer.hashCode(this.index);
        }

        public String toString() {
            return "ClickResult(word=" + this.word + ", index=" + this.index + ")";
        }

        public ClickResult(String word, int i) {
            Intrinsics.checkNotNullParameter(word, "word");
            this.word = word;
            this.index = i;
        }


    }
}
