package com.lolaspeak.lolaspeak.modules.pronunciationdetails.model;

import androidx.media3.common.MimeTypes;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TranscriptionElementItem.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 %2\u00020\u0001:\u0002$%BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0013\"\u0004\b\u001a\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "", "symb", "", "audio", "watchVideoId", "", "watchVideoCover", "watchImageCover", "startIndex", "endIndex", "recognitionState", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$RecognitionState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IILcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$RecognitionState;)V", "getSymb", "()Ljava/lang/String;", "getAudio", "getWatchVideoId", "()I", "getWatchVideoCover", "getWatchImageCover", "getStartIndex", "setStartIndex", "(I)V", "getEndIndex", "setEndIndex", "getRecognitionState", "()Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$RecognitionState;", "setRecognitionState", "(Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$RecognitionState;)V", "isIn", "", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "RecognitionState", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TranscriptionElementItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String audio;
    private int endIndex;
    private RecognitionState recognitionState;
    private int startIndex;
    private final String symb;
    private final String watchImageCover;
    private final String watchVideoCover;
    private final int watchVideoId;

    public TranscriptionElementItem(String symb, String audio, int i, String watchVideoCover, String watchImageCover, int i2, int i3, RecognitionState recognitionState) {
        Intrinsics.checkNotNullParameter(symb, "symb");
        Intrinsics.checkNotNullParameter(audio, "audio");
        Intrinsics.checkNotNullParameter(watchVideoCover, "watchVideoCover");
        Intrinsics.checkNotNullParameter(watchImageCover, "watchImageCover");
        Intrinsics.checkNotNullParameter(recognitionState, "recognitionState");
        this.symb = symb;
        this.audio = audio;
        this.watchVideoId = i;
        this.watchVideoCover = watchVideoCover;
        this.watchImageCover = watchImageCover;
        this.startIndex = i2;
        this.endIndex = i3;
        this.recognitionState = recognitionState;
    }

    public final String getSymb() {
        return this.symb;
    }

    public final String getAudio() {
        return this.audio;
    }

    public final int getWatchVideoId() {
        return this.watchVideoId;
    }

    public final String getWatchVideoCover() {
        return this.watchVideoCover;
    }

    public final String getWatchImageCover() {
        return this.watchImageCover;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final void setStartIndex(int i) {
        this.startIndex = i;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final void setEndIndex(int i) {
        this.endIndex = i;
    }

    public /* synthetic */ TranscriptionElementItem(String str, String str2, int i, String str3, String str4, int i2, int i3, RecognitionState recognitionState, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, str4, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? RecognitionState.NONE : recognitionState);
    }

    public final RecognitionState getRecognitionState() {
        return this.recognitionState;
    }

    public final void setRecognitionState(RecognitionState recognitionState) {
        Intrinsics.checkNotNullParameter(recognitionState, "<set-?>");
        this.recognitionState = recognitionState;
    }

    public final boolean isIn(List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(indices, "indices");
        List<WordIndex> list = indices;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (WordIndex wordIndex : list) {
            if (wordIndex.getStart() <= this.startIndex && wordIndex.getEnd() >= this.endIndex) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TranscriptionElementItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$RecognitionState;", "", "<init>", "(Ljava/lang/String;I)V", "CORRECT", "ERROR", "INCORRECT", "NONE", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RecognitionState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RecognitionState[] $VALUES;
        public static final RecognitionState CORRECT = new RecognitionState("CORRECT", 0);
        public static final RecognitionState ERROR = new RecognitionState("ERROR", 1);
        public static final RecognitionState INCORRECT = new RecognitionState("INCORRECT", 2);
        public static final RecognitionState NONE = new RecognitionState("NONE", 3);

        private static final /* synthetic */ RecognitionState[] $values() {
            return new RecognitionState[]{CORRECT, ERROR, INCORRECT, NONE};
        }

        public static EnumEntries<RecognitionState> getEntries() {
            return $ENTRIES;
        }

        public static RecognitionState valueOf(String str) {
            return (RecognitionState) Enum.valueOf(RecognitionState.class, str);
        }

        public static RecognitionState[] values() {
            return (RecognitionState[]) $VALUES.clone();
        }

        private RecognitionState(String str, int i) {
        }

        static {
            RecognitionState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: TranscriptionElementItem.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem$Companion;", "", "<init>", "()V", "createFromModel", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "element", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TranscriptionElementItem createFromModel(TranscriptionElement element) {
            Intrinsics.checkNotNullParameter(element, "element");
            String symb = element.getSymb();
            String audio = element.getAudio();
            int watchVideoId = element.getWatchVideoId();
            String watchVideoCover = element.getWatchVideoCover();
            if (watchVideoCover == null) {
                watchVideoCover = "";
            }
            String watchImageCover = element.getWatchImageCover();
            return new TranscriptionElementItem(symb, audio, watchVideoId, watchVideoCover, watchImageCover == null ? "" : watchImageCover, 0, 0, null, 224, null);
        }
    }
}
