package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* compiled from: PronunciationTranscriptionView.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J(\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\b\b\u0001\u0010\u0018\u001a\u00020\u0007H\u0002¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/PronunciationTranscriptionView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clearFormatting", "", "setTargetSymbols", "targetSymbols", "", "", "setPronunciationResult", "result", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "setSpanWithIndices", "spannable", "Landroid/text/Spannable;", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "color", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PronunciationTranscriptionView extends AppCompatTextView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PronunciationTranscriptionView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PronunciationTranscriptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PronunciationTranscriptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextColor(context.getColor(R.color.text_label04));
    }

    public /* synthetic */ PronunciationTranscriptionView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void clearFormatting() {
        setText(getText().toString());
    }

    public final void setTargetSymbols(List<String> targetSymbols) {
        Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
        if (targetSymbols.isEmpty()) {
            return;
        }
        SpannableString spannableString = new SpannableString(getText());
        List<String> list = targetSymbols;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Regex regex = new Regex((String) it.next());
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            arrayList.add(SequencesKt.toList(SequencesKt.map(Regex.findAll$default(regex, text, 0, 2, null), new Function1() { // from class: com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    WordIndex targetSymbols$lambda$0$0;
                    targetSymbols$lambda$0$0 = PronunciationTranscriptionView.setTargetSymbols$lambda$0$0((MatchResult) obj);
                    return targetSymbols$lambda$0$0;
                }
            })));
        }
        List<WordIndex> flatten = CollectionsKt.flatten(arrayList);
        if (flatten.isEmpty()) {
            return;
        }
        for (WordIndex wordIndex : flatten) {
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.warnings_blue)), wordIndex.getStart(), wordIndex.getEnd(), 33);
        }
        setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WordIndex setTargetSymbols$lambda$0$0(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new WordIndex(it.getRange().getFirst(), it.getRange().getLast() + 1);
    }

    public final void setPronunciationResult(ProcessedPronunciationResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        SpannableString spannableString = new SpannableString(result.getTranscription());
        setSpanWithIndices(spannableString, result.getIncorrectIndices(), ContextCompat.getColor(getContext(), R.color.warnings_red));
        setSpanWithIndices(spannableString, result.getCorrectIndices(), ContextCompat.getColor(getContext(), R.color.warnings_green));
        setSpanWithIndices(spannableString, result.getErrorIndices(), ContextCompat.getColor(getContext(), R.color.warnings_yellow));
        setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    private final void setSpanWithIndices(Spannable spannable, List<WordIndex> indices, int color) {
        for (WordIndex wordIndex : indices) {
            if (wordIndex.getEnd() > spannable.length()) {
                wordIndex.setEnd(spannable.length());
            }
            spannable.setSpan(new ForegroundColorSpan(color), wordIndex.getStart(), wordIndex.getEnd(), 33);
        }
    }
}
