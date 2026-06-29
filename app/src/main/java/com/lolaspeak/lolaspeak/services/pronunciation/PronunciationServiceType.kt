package com.lolaspeak.lolaspeak.services.pronunciation;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndexKt;
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse;
import io.sentry.SentryEvent;
import io.sentry.protocol.Response;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.Typography;

/* compiled from: PronunciationServiceType.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType;", "", "setServerUrl", "", "url", "", "recognize", "filepath", "target", "cancel", "setListener", "listener", "Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType$PronunciationListener;", "setIsBeginnerModel", "value", "", "PronunciationListener", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface PronunciationServiceType {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String OUTPUT_FILE_NAME = "pronunciation.wav";
    public static final String SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p$$swd";
    public static final String SERVICE_PATH = "http://157.245.24.198:81";
    public static final String SERVICE_USER_NAME = "ipa-recognizer-user";

    void cancel();

    void recognize(String filepath, String target);

    void setIsBeginnerModel(boolean value);

    void setListener(PronunciationListener listener);

    void setServerUrl(String url);

    /* compiled from: PronunciationServiceType.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType$PronunciationListener;", "", "pronunciationOnError", "", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "pronunciationOnRecognized", "type", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/PronunciationResponse;", "filePath", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PronunciationListener {
        default void pronunciationOnError(Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
        }

        default void pronunciationOnRecognized(PronunciationResponse response, String filePath) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
        }

        /* compiled from: PronunciationServiceType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void pronunciationOnError(PronunciationListener pronunciationListener, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                PronunciationListener.super.pronunciationOnError(exception);
            }

            @Deprecated
            public static void pronunciationOnRecognized(PronunciationListener pronunciationListener, PronunciationResponse response, String filePath) {
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                PronunciationListener.super.pronunciationOnRecognized(response, filePath);
            }
        }
    }

    /* compiled from: PronunciationServiceType.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/pronunciation/PronunciationServiceType$Companion;", "", "<init>", "()V", "SERVICE_PATH", "", "SERVICE_USER_NAME", "SERVICE_PASSWORD", "OUTPUT_FILE_NAME", "SKIP_SYMBOLS", "", "", "processRecognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "transcription", "sensitivity", "", "results", "", "targetSymbols", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public static final String OUTPUT_FILE_NAME = "pronunciation.wav";
        public static final String SERVICE_PASSWORD = "ip@-r3c0gn!z3r-p$$swd";
        public static final String SERVICE_PATH = "http://157.245.24.198:81";
        public static final String SERVICE_USER_NAME = "ipa-recognizer-user";
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final List<Character> SKIP_SYMBOLS = CollectionsKt.listOf((Object[]) new Character[]{'.', (char) 712, (char) 716, Character.valueOf(Typography.middleDot)});

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ProcessedPronunciationResult processRecognitionResult$default(Companion companion, String str, int i, List list, List list2, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                list2 = CollectionsKt.emptyList();
            }
            return companion.processRecognitionResult(str, i, list, list2);
        }

        public final ProcessedPronunciationResult processRecognitionResult(String transcription, int sensitivity, List<Float> results, List<String> targetSymbols) {
            Intrinsics.checkNotNullParameter(transcription, "transcription");
            Intrinsics.checkNotNullParameter(results, "results");
            Intrinsics.checkNotNullParameter(targetSymbols, "targetSymbols");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            String str = transcription;
            ArrayList arrayList4 = new ArrayList();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= str.length()) {
                    break;
                }
                char charAt = str.charAt(i2);
                int i4 = i3 + 1;
                Pair pair = SKIP_SYMBOLS.contains(Character.valueOf(charAt)) ? null : TuplesKt.to(Character.valueOf(charAt), new WordIndex(i3, i4));
                if (pair != null) {
                    arrayList4.add(pair);
                }
                i2++;
                i3 = i4;
            }
            ArrayList arrayList5 = arrayList4;
            int i5 = 0;
            for (Object obj : arrayList5) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair2 = (Pair) obj;
                if (((Character) pair2.getFirst()).charValue() != ' ') {
                    Float f = (Float) CollectionsKt.getOrNull(results, i5);
                    float floatValue = (f != null ? f.floatValue() : 0.0f) * 100;
                    if (floatValue == 0.0f) {
                        arrayList.add(pair2.getSecond());
                    } else {
                        float f2 = sensitivity;
                        if (floatValue < f2) {
                            arrayList3.add(pair2.getSecond());
                        } else if (floatValue >= f2) {
                            arrayList2.add(pair2.getSecond());
                        }
                        i5 = i6;
                    }
                }
                i5 = i6;
            }
            List mutableList = CollectionsKt.toMutableList((Collection) WordIndexKt.getMerged(arrayList));
            List<WordIndex> mutableList2 = CollectionsKt.toMutableList((Collection) WordIndexKt.getMerged(arrayList3));
            List<WordIndex> mutableList3 = CollectionsKt.toMutableList((Collection) WordIndexKt.getMerged(arrayList2));
            List<String> list = targetSymbols;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList6.add(SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex((String) it.next()), str, 0, 2, null), new Function1() { // from class: com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        WordIndex processRecognitionResult$lambda$2$0;
                        processRecognitionResult$lambda$2$0 = PronunciationServiceType.Companion.processRecognitionResult$lambda$2$0((MatchResult) obj2);
                        return processRecognitionResult$lambda$2$0;
                    }
                })));
            }
            List flatten = CollectionsKt.flatten(arrayList6);
            if (targetSymbols.isEmpty() || flatten.isEmpty()) {
                int i7 = 0;
                for (WordIndex wordIndex : mutableList3) {
                    i7 += wordIndex.getEnd() - wordIndex.getStart();
                }
                for (WordIndex wordIndex2 : mutableList2) {
                    i += wordIndex2.getEnd() - wordIndex2.getStart();
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : arrayList5) {
                    if (((Character) ((Pair) obj2).getFirst()).charValue() != ' ') {
                        arrayList7.add(obj2);
                    }
                }
                float size = ((i7 + (i * 0.5f)) / arrayList7.size()) * 100;
                return new ProcessedPronunciationResult(transcription, mutableList, mutableList3, mutableList2, Float.isNaN(size) ? 0.0f : size);
            }
            ArrayList arrayList8 = new ArrayList();
            ArrayList<WordIndex> arrayList9 = new ArrayList();
            ArrayList<WordIndex> arrayList10 = new ArrayList();
            List<WordIndex> list2 = flatten;
            for (WordIndex wordIndex3 : list2) {
                Iterator it2 = mutableList.iterator();
                while (it2.hasNext()) {
                    if (((WordIndex) it2.next()).contains(wordIndex3)) {
                        arrayList8.add(wordIndex3);
                    }
                }
                Iterator it3 = mutableList3.iterator();
                while (it3.hasNext()) {
                    if (((WordIndex) it3.next()).contains(wordIndex3)) {
                        arrayList9.add(wordIndex3);
                    }
                }
                Iterator it4 = mutableList2.iterator();
                while (it4.hasNext()) {
                    if (((WordIndex) it4.next()).contains(wordIndex3)) {
                        arrayList10.add(wordIndex3);
                    }
                }
            }
            int i8 = 0;
            for (WordIndex wordIndex4 : arrayList9) {
                i8 += wordIndex4.getEnd() - wordIndex4.getStart();
            }
            int i9 = 0;
            for (WordIndex wordIndex5 : arrayList10) {
                i9 += wordIndex5.getEnd() - wordIndex5.getStart();
            }
            float f3 = i8 + (i9 * 0.5f);
            for (WordIndex wordIndex6 : list2) {
                i += wordIndex6.getEnd() - wordIndex6.getStart();
            }
            float f4 = (f3 / i) * 100;
            return new ProcessedPronunciationResult(transcription, arrayList8, arrayList9, arrayList10, Float.isNaN(f4) ? 0.0f : f4);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WordIndex processRecognitionResult$lambda$2$0(MatchResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new WordIndex(it.getRange().getFirst(), it.getRange().getLast() + 1);
        }
    }
}
