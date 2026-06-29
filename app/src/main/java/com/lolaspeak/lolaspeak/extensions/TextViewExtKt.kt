package com.lolaspeak.lolaspeak.extensions;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: TextViewExt.kt */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a*\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0001\u0010\f\u001a\u00020\r\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\b\b\u0003\u0010\f\u001a\u00020\r¨\u0006\u000f"}, d2 = {"strikeThrough", "", "Landroid/widget/TextView;", "setLinkingResult", "result", "", "setText", "text", "", "coloringIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "colorRes", "", "clearFormatting", "app_lolaspeakProdRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TextViewExtKt {
    public static final void strikeThrough(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setPaintFlags(textView.getPaintFlags() | 16);
    }

    public static final void setLinkingResult(TextView textView, boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        SpannableString spannableString = new SpannableString(textView.getText());
        Regex regex = new Regex("‿");
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Iterator it = SequencesKt.toList(SequencesKt.map(Regex.findAll$default(regex, text, 0, 2, null), new Function1() { // from class: com.lolaspeak.lolaspeak.extensions.TextViewExtKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int linkingResult$lambda$0;
                linkingResult$lambda$0 = TextViewExtKt.setLinkingResult$lambda$0((MatchResult) obj);
                return Integer.valueOf(linkingResult$lambda$0);
            }
        })).iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (intValue > 0 && intValue < textView.getText().length() - 1) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(textView.getContext(), z ? R.color.warnings_green : R.color.warnings_red)), intValue - 1, intValue + 2, 33);
            }
        }
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int setLinkingResult$lambda$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRange().getFirst();
    }

    public static final void setText(TextView textView, String text, List<WordIndex> coloringIndices, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(coloringIndices, "coloringIndices");
        SpannableString spannableString = new SpannableString(text);
        for (WordIndex wordIndex : coloringIndices) {
            if (wordIndex.getEnd() > text.length()) {
                return;
            } else {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(textView.getContext(), i)), wordIndex.getStart(), wordIndex.getEnd(), 33);
            }
        }
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    public static /* synthetic */ void clearFormatting$default(TextView textView, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        clearFormatting(textView, i);
    }

    public static final void clearFormatting(TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(textView.getText().toString());
        if (i != 0) {
            textView.setTextColor(textView.getContext().getColor(i));
        }
    }
}
