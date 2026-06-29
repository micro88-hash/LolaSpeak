package com.lolaspeak.lolaspeak.modules.custompractice.model;

import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AiTabLayoutItemType.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "", "tabPosition", "", "aiContentType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "<init>", "(Ljava/lang/String;IILcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;)V", "getTabPosition", "()I", "getAiContentType", "()Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "AI_CHAT", "ACCENT", "GRAMMAR", "WORDS", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AiTabLayoutItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AiTabLayoutItemType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final AiContentType aiContentType;
    private final int tabPosition;
    public static final AiTabLayoutItemType AI_CHAT = new AiTabLayoutItemType("AI_CHAT", 0, 0, AiContentType.AI_CHAT);
    public static final AiTabLayoutItemType ACCENT = new AiTabLayoutItemType("ACCENT", 1, 1, AiContentType.PHRASES);
    public static final AiTabLayoutItemType GRAMMAR = new AiTabLayoutItemType("GRAMMAR", 2, 2, AiContentType.GRAMMAR_EXERCISE);
    public static final AiTabLayoutItemType WORDS = new AiTabLayoutItemType(JourneyWordsProgressRequest.TYPE_WORDS, 3, 3, AiContentType.WORDS);

    private static final /* synthetic */ AiTabLayoutItemType[] $values() {
        return new AiTabLayoutItemType[]{AI_CHAT, ACCENT, GRAMMAR, WORDS};
    }

    public static EnumEntries<AiTabLayoutItemType> getEntries() {
        return $ENTRIES;
    }

    public static AiTabLayoutItemType valueOf(String str) {
        return (AiTabLayoutItemType) Enum.valueOf(AiTabLayoutItemType.class, str);
    }

    public static AiTabLayoutItemType[] values() {
        return (AiTabLayoutItemType[]) $VALUES.clone();
    }

    private AiTabLayoutItemType(String str, int i, int i2, AiContentType aiContentType) {
        this.tabPosition = i2;
        this.aiContentType = aiContentType;
    }

    public final int getTabPosition() {
        return this.tabPosition;
    }

    public final AiContentType getAiContentType() {
        return this.aiContentType;
    }

    static {
        AiTabLayoutItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AiTabLayoutItemType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType$Companion;", "", "<init>", "()V", "fromAiContentType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "value", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentType;", "getByPosition", "position", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        /* compiled from: AiTabLayoutItemType.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AiTabLayoutItemType fromAiContentType(AiContentType value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int i = WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
            if (i == 1 || i == 2) {
                return AiTabLayoutItemType.GRAMMAR;
            }
            if (i == 3) {
                return AiTabLayoutItemType.ACCENT;
            }
            if (i == 4) {
                return AiTabLayoutItemType.WORDS;
            }
            return AiTabLayoutItemType.AI_CHAT;
        }

        public final AiTabLayoutItemType getByPosition(int position) {
            Object obj;
            Iterator<E> it = AiTabLayoutItemType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AiTabLayoutItemType) obj).getTabPosition() == position) {
                    break;
                }
            }
            AiTabLayoutItemType aiTabLayoutItemType = (AiTabLayoutItemType) obj;
            return aiTabLayoutItemType == null ? AiTabLayoutItemType.AI_CHAT : aiTabLayoutItemType;
        }
    }

    public static final /* synthetic */ class WhenMappings {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AiContentType.values().length];
        try {
            iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiContentType.PHRASES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiContentType.WORDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }


    public static final /* synthetic */ class WhenMappings1 {
    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

    static {
        int[] iArr = new int[AiContentType.values().length];
        try {
            iArr[AiContentType.GRAMMAR_SPEAKING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[AiContentType.GRAMMAR_EXERCISE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[AiContentType.PHRASES.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[AiContentType.WORDS.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        $EnumSwitchMapping$0 = iArr;
    }
        }

}
